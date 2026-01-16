package org.example.util;

import org.mindrot.jbcrypt.BCrypt;

/**
 * BCrypt автомат добавляет соль к паролю
 */
public class PasswordUtil {

    public static String hashPassword(String password) {
        // пароль пустой возвращаем null
        if (password == null || password.isEmpty()) {
            return null;
        }
        try {
            //создает соль
            //хэширует пароль с солью
            //возвращает хэш
            return BCrypt.hashpw(password, BCrypt.gensalt(12));
        } catch (Exception e) {
            // Если ошибка при хешировании возвращаем null
            System.err.println("Ошибка хеширования пароля: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    public static boolean checkPassword(String password, String hashedPassword) {
        // если параметры пустые возвращаем false
        if (password == null || hashedPassword == null || hashedPassword.isEmpty()) {
            return false;
        }

        if (!hashedPassword.startsWith("$2a$") && !hashedPassword.startsWith("$2b$")) {
            return password.equals(hashedPassword);
        }

        try {
            //извлекается соль из хэшированного пароля
            //хэшируется введенный пароль с этой же солью
            //сравниваются
            return BCrypt.checkpw(password, hashedPassword);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}


