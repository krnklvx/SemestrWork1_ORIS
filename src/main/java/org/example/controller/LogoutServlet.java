package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Сервлет для выхода из системы
 */

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    
    /**
     *  выход из системы
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Получаем сессию false не создавать новую если её нет
        HttpSession session = request.getSession(false);
        
        // Если сессия существует то уничтожаем её
        if (session != null) {
            // invalidate() полностью удаляет сессию и все данные в ней
            session.invalidate();
        }
        
        // Перенаправляем на страницу входа
        response.sendRedirect(request.getContextPath() + "/login");
    }
}


