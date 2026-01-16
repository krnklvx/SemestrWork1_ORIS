package org.example.dao;

import org.example.model.Customer;
import org.example.util.DatabaseConnection;

import java.sql.*;

public class CustomerDao {
    
    /**
     * пользователя по email
     * при входе в систему
     */
    public Customer findByEmail(String email) {
        //  если  пустой -  null
        if (email == null || email.isEmpty()) {
            return null;
        }

        //строим sql запрос
        String sql = "SELECT * FROM customers WHERE LOWER(TRIM(email)) = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email.toLowerCase().trim());
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapRowToCustomer(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * находит пользователя по ID
     */
    public Customer findById(Long id) {
        if (id == null) {
            return null;
        }
        
        String sql = "SELECT * FROM customers WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapRowToCustomer(rs);
            }
        } catch (SQLException e) {
            System.err.println("CustomerDao: Ошибка при поиске пользователя по ID: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * пользователя по имени пользователя
     * при регистрации для уникальности имени
     */
    public Customer findByUsername(String username) {
        String sql = "SELECT * FROM customers WHERE username = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, username);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapRowToCustomer(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * Обновляет данные пользователя
     * Обновляет телефон и адрес
     */
    public boolean update(Customer customer) {
        if (customer == null || customer.getId() == null) {
            return false;
        }
        
        // SQL запрос: обновляем только телефон и адрес
        String sql = "UPDATE customers SET phone = ?, address = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // Устанавливаем параметры
            stmt.setString(1, customer.getPhone() != null ? customer.getPhone().trim() : null);
            stmt.setString(2, customer.getAddress() != null ? customer.getAddress().trim() : null);
            stmt.setLong(3, customer.getId());
            
            // Выполняем обновление
            int rowsAffected = stmt.executeUpdate();
            
            // пользователь найден и обновлён
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("CustomerDao: Ошибка при обновлении пользователя: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    /**
     * Удаляет пользователя по ID
     true юзер удалён false не найден
     */
    public boolean deleteById(Long id) {
        if (id == null) {
            return false;
        }
        
        // SQL запрос: удаляем пользователя по ID
        // CASCADE в базе данных удалит связанные заказы
        String sql = "DELETE FROM customers WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            // Выполняем удаление
            int rowsAffected = stmt.executeUpdate();
            
            // пользователь найден и удалён
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("CustomerDao: Ошибка при удалении пользователя: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
    
    /**
     * Сохраняет нового юзера в бд
     */

    public Customer save(Customer customer) {
        if (customer == null) {
            return null;
        }
        
        //  новую запись в таблицу customers
        // RETURNING id сгенерированный сйди новой записи
        String sql = "INSERT INTO customers (username, email, password, phone, address) VALUES (?, ?, ?, ?, ?) RETURNING id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, customer.getUsername());
            stmt.setString(2, customer.getEmail());
            stmt.setString(3, customer.getPassword());
            stmt.setString(4, customer.getPhone());
            stmt.setString(5, customer.getAddress());
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                // Получаем айди из результата
                Long id = rs.getLong("id");
                // Устанавливаем айди в customer
                customer.setId(id);
                
                System.out.println("Пользователь успешно сохранен: ID=" + customer.getId() + ", email=" + customer.getEmail());
            } else {
                System.err.println("Ошибка: не удалось получить ID сохраненного пользователя");
                return null;
            }
        } catch (SQLException e) {
            System.err.println("Ошибка сохранения пользователя в БД: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
        return customer;
    }
    
    /**
     *  из ResultSet в Customer
     */
    private Customer mapRowToCustomer(ResultSet rs) throws SQLException {
        Customer customer = new Customer();
        
        customer.setId(rs.getLong("id"));
        customer.setUsername(rs.getString("username"));
        customer.setEmail(rs.getString("email"));
        customer.setPassword(rs.getString("password"));
        customer.setPhone(rs.getString("phone"));
        customer.setAddress(rs.getString("address"));
        
        return customer;
    }
}
