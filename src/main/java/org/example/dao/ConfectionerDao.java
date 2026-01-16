package org.example.dao;

import org.example.model.Confectioner;
import org.example.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ConfectionerDao {
    
    /**
     * Находит кондитера по айди
     * для получения инфо о кондитере
     */
    public Confectioner findById(Long id) {
        String sql = "SELECT * FROM confectioners WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id); //
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                // Кондитер найден  в объект
                return mapRowToConfectioner(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Кондитер не найден
    }
    
    /**
     * Находит всех кондитеров из бд
     * для отображения списка кондитеров
     **/

    public List<Confectioner> findAll() {
        List<Confectioner> confectioners = new ArrayList<>();
        
        // все кондитеры по рейтингу
        String sql = "SELECT * FROM confectioners ORDER BY rating DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) { // Выполняем запрос сразу
            
            // по всем строкам результата
            while (rs.next()) {
                // каждую строку в Confectioner и в список
                confectioners.add(mapRowToConfectioner(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return confectioners; // список кондитеров
    }
    
    /**
     *  из ResultSet в Confectioner
     */
    private Confectioner mapRowToConfectioner(ResultSet rs) throws SQLException {
        Confectioner confectioner = new Confectioner();
        
        confectioner.setId(rs.getLong("id"));
        confectioner.setName(rs.getString("name"));
        confectioner.setDescription(rs.getString("description"));
        confectioner.setPhone(rs.getString("phone"));
        confectioner.setImageUrl(rs.getString("image_url"));
        confectioner.setRating(rs.getDouble("rating"));
        
        return confectioner;
    }
}
