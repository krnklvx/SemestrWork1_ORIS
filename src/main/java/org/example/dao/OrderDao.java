package org.example.dao;

import org.example.model.Order;
import org.example.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class OrderDao {
    
    /**
     * все заказы заказчика
     *  для списка заказов в профиле
     */

    public List<Order> findByCustomerId(Long customerId) {
        List<Order> orders = new ArrayList<>();

        String sql = "SELECT o.*, c.name as cake_name, c.image_url as cake_image_url, cf.name as confectioner_name " +
                     "FROM orders o " +
                     "JOIN cakes c ON o.cake_id = c.id " +
                     "JOIN confectioners cf ON o.confectioner_id = cf.id " +
                     "WHERE o.customer_id = ? ORDER BY o.order_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, customerId);
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                orders.add(mapRowToOrder(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }
    
    /**
     * Сохраняет заказ в бд
     * при создании заказа
     */

    public Order save(Order order) {
        String sql = "INSERT INTO orders (customer_id, confectioner_id, cake_id, order_date, status, total_price) " +
                     "VALUES (?, ?, ?, ?, ?, ?) RETURNING id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, order.getCustomerId());
            stmt.setLong(2, order.getConfectionerId());
            stmt.setLong(3, order.getCakeId());

            stmt.setTimestamp(4, Timestamp.valueOf(order.getOrderDate()));
            stmt.setString(5, order.getStatus());
            stmt.setDouble(6, order.getTotalPrice());
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Long id = rs.getLong("id");
                order.setId(id);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return order;
    }
    
    /**
     * Удаляет заказ по ID и customer_id
     */
    public boolean deleteByIdAndCustomerId(Long orderId, Long customerId) {
        // удаляем заказ если он опред заказчика
        String sql = "DELETE FROM orders WHERE id = ? AND customer_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, orderId);
            stmt.setLong(2, customerId);
            
            // колво удалённых строк
            int rowsAffected = stmt.executeUpdate();
            
            // > 0  строка удалена
            // = 0 заказ не найден или не пользователя
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false; // Заказ не удалён
    }
    
    /**
     * из ResultSet в Order
     */
    private Order mapRowToOrder(ResultSet rs) throws SQLException {
        Order order = new Order();
        
        order.setId(rs.getLong("id"));
        order.setCustomerId(rs.getLong("customer_id"));
        order.setConfectionerId(rs.getLong("confectioner_id"));
        order.setCakeId(rs.getLong("cake_id"));
        // Преобразуем Timestamp из БД в LocalDateTime для Java
        order.setOrderDate(rs.getTimestamp("order_date").toLocalDateTime());
        order.setStatus(rs.getString("status"));
        order.setTotalPrice(rs.getDouble("total_price"));
        
        order.setCakeName(rs.getString("cake_name"));
        order.setCakeImageUrl(rs.getString("cake_image_url"));
        order.setConfectionerName(rs.getString("confectioner_name"));
        
        return order;
    }
}
