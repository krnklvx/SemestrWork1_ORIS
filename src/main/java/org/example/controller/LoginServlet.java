package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.model.Customer;
import org.example.service.CustomerService;

import java.io.IOException;

/**
 * Сервлет для аутентификации
 * показ формы и проверку данных
 */

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    
    private CustomerService customerService;
    

    @Override
    public void init() throws ServletException {
        customerService = (CustomerService) getServletContext().getAttribute("customerService");
    }
    
    // показ страницы входа

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Проверяем параметр registered в URL /login?registered=true
        String registered = request.getParameter("registered");

        if ("true".equals(registered)) {
            request.setAttribute("success", "Регистрация успешна! Теперь войдите в систему.");
        }
        request.setAttribute("contextPath", request.getContextPath());
        request.getRequestDispatcher("/login.ftlh").forward(request, response);
    }
    
    /**
     * Обрабатывает POST запрос - отправка формы входа
     * Вызывается когда пользователь нажимает кнопку "Войти"
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        
        // Получаем данные из формы
        String email = request.getParameter("email");     // из <input name="email">
        String password = request.getParameter("password"); // из <input name="password">
        
        if (email == null || password == null || email.trim().isEmpty() || password.isEmpty()) {
            // Если пусто - ошибку и форму снова
            request.setAttribute("error", "Введите email и пароль");
            request.setAttribute("contextPath", request.getContextPath());
            request.getRequestDispatcher("/login.ftlh").forward(request, response);
            return;
        }
        
        // Нормализация email
        email = email.trim().toLowerCase();
        
        // сервис для проверки email и пароля
        Customer customer = customerService.login(email, password);
        
        if (customer != null) {
            // Пользователь найден и пароль верный Создаём сессию или находим существующую
            HttpSession session = request.getSession();
            
            // Сохраняем в сессию
            session.setAttribute("user", customer);
            session.setAttribute("userId", customer.getId());
            

            // PRG паттерн - Post-Redirect-Get sendRedirect делает GET запрос на /profile
            response.sendRedirect(request.getContextPath() + "/profile");
        } else {
            // Пользователь не найден или пароль неверный
            // ошибку и форму снова
            request.setAttribute("error", "Неверный email или пароль");
            request.setAttribute("contextPath", request.getContextPath());
            request.getRequestDispatcher("/login.ftlh").forward(request, response);
        }
    }
}
