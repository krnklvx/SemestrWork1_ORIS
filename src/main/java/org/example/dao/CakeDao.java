package org.example.dao;

import org.example.model.Cake;
import org.example.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class CakeDao {
    
    /**
     * Находит торт по ID
     * при создании заказа
     * */

    public Cake findById(Long id) {
        String sql = "SELECT * FROM cakes WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // Подставляем айди в параметр запроса
            stmt.setLong(1, id);
            
            // Выполняем запрос олучаем результат
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                // Торт найден преобразуем в объект Cake
                return mapRowToCake(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Торт не найден
    }
    
    /**
     * Находит все торты определенного кондитера
     * Используется для каталога кондитера
     */

    public List<Cake> findByConfectionerId(Long confectionerId) {
        List<Cake> cakes = new ArrayList<>();


        // соединяем с промежуточной таблицей
        // фильтруем по айди кондитера
        // сортируем по айди торта
        String sql = "SELECT c.* FROM cakes c " +
                     "JOIN confectioner_cake cc ON c.id = cc.cake_id " +
                     "WHERE cc.confectioner_id = ? ORDER BY c.id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, confectionerId);
            
            ResultSet rs = stmt.executeQuery();
            
            // по всем строкам рез
            while (rs.next()) {
                //  в объект Cake и в список
                cakes.add(mapRowToCake(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cakes; // список тортов (мб пустым)
    }
    
    /**
     * из ResultSet в объект Cake
     */
    private Cake mapRowToCake(ResultSet rs) throws SQLException {
        Cake cake = new Cake();
        
        // Заполняем из результата запроса
        cake.setId(rs.getLong("id"));
        cake.setName(rs.getString("name"));
        cake.setSku(rs.getString("sku"));
        cake.setPrice(rs.getDouble("price"));
        cake.setImageUrl(rs.getString("image_url"));
        
        return cake;
    }
}
