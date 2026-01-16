package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.model.Customer;
import org.example.service.CustomerService;

import java.io.IOException;

/**
 * Сервлет для регистрации новых пользователей
 */

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    
    private CustomerService customerService;

    @Override
    public void init() throws ServletException {
        customerService = (CustomerService) getServletContext().getAttribute("customerService");
    }
    
    /**
     * показ формы регистрации
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setAttribute("contextPath", request.getContextPath());
        request.getRequestDispatcher("/register.ftlh").forward(request, response);
    }
    
    /**
     * отправка формы регистрации
     * когда нажимает "Зарегистрироваться"
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        // Получаем данные из формы
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        
        // проверяем что обязательные поля заполнены
        if (username == null || username.isEmpty() || 
            email == null || email.isEmpty() || 
            password == null || password.isEmpty()) {
            
            // Если нет показываем ошибку
            request.setAttribute("error", "Заполните все обязательные поля");
            request.setAttribute("contextPath", request.getContextPath());
            request.getRequestDispatcher("/register.ftlh").forward(request, response);
            return;
        }
        
        // сервис для регистрации нового пользователя
        // Сервис проверит уник email и username захеширует пароль сохранит в БД
        Customer customer = customerService.register(username, email, password, phone, address);
        
        if (customer != null) {
            // Регистрация успешна
            // Перенаправляем на страницу входа с параметром registered=true
            response.sendRedirect(request.getContextPath() + "/login?registered=true");
        } else {
            // Регистрация не удалась
            // форму снова с сообщением об ошибке
            request.setAttribute("error", "Пользователь с таким email или именем уже существует");
            request.setAttribute("contextPath", request.getContextPath());
            request.getRequestDispatcher("/register.ftlh").forward(request, response);
        }
    }
}
