package org.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DatabaseConnection {
    
    // URL для подключения к базе данных PostgreSQL
    private static final String URL = "jdbc:postgresql://localhost:5432/CakeShopSystem";
    
    private static final String USER = "krnklvx";
    
    private static final String PASSWORD = "Lomerass1)";

    static {
        try {
            // загрузка драйвера PostgreSQL
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            // драйвер не найден исключение
            throw new RuntimeException("PostgreSQL драйвер не найден", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        // ищет драйвер
        // создаёт соединение с бд
        // возвращает Connection
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
