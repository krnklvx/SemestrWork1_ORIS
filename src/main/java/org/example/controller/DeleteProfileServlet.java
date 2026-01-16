package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.service.CustomerService;

import java.io.IOException;

/**
 * Сервлет для удаления аккаунта пользователя
 * Обрабатывает POST запросы для удаления профиля пользователя
 */
@WebServlet("/deleteProfile")
public class DeleteProfileServlet extends HttpServlet {
    
    private CustomerService customerService;
    
    @Override
    public void init() throws ServletException {
        customerService = (CustomerService) getServletContext().getAttribute("customerService");
        if (customerService == null) {
            throw new ServletException("CustomerService не инициализирован в ServletContext.");
        }
    }
    
    /**
     * Обрабатывает POST запрос на удаление аккаунта
     * Требует подтверждения через параметр confirm=true
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Устанавливаем кодировку для корректной обработки русских символов
        request.setCharacterEncoding("UTF-8");
        
        // Получаем сессию (false = не создавать новую, если её нет)
        HttpSession session = request.getSession(false);
        
        // Проверяем, залогинен ли пользователь
        if (session == null || session.getAttribute("user") == null) {
            // Если не залогинен - перенаправляем на страницу входа
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        // Получаем ID пользователя из сессии
        Long customerId = (Long) session.getAttribute("userId");
        if (customerId == null) {
            // Если ID пользователя нет в сессии - перенаправляем на вход
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        // Проверяем подтверждение удаления
        String confirm = request.getParameter("confirm");
        if (!"true".equals(confirm)) {
            // Если подтверждение не получено - возвращаем на профиль
            response.sendRedirect(request.getContextPath() + "/profile?error=deleteAccount");
            return;
        }
        
        // Удаляем аккаунт через сервис
        boolean deleted = customerService.deleteAccount(customerId);
        
        if (deleted) {
            // Если удаление успешно - уничтожаем сессию и перенаправляем на главную
            session.invalidate();
            // PRG паттерн - Post-Redirect-Get (предотвращает повторную отправку формы)
            response.sendRedirect(request.getContextPath() + "/?accountDeleted=true");
        } else {
            // Если удаление не удалось - перенаправляем на профиль с ошибкой
            response.sendRedirect(request.getContextPath() + "/profile?error=deleteAccount");
        }
    }
}





