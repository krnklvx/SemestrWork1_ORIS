package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.model.Customer;
import org.example.model.Order;
import org.example.service.CustomerService;
import org.example.service.OrderService;

import java.io.IOException;
import java.util.List;

/**
 * Сервлет для отображения профиля пользователя и его заказов
 */
@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    
    private OrderService orderService;
    private CustomerService customerService;
    

    @Override
    public void init() throws ServletException {
        orderService = (OrderService) getServletContext().getAttribute("orderService");
        customerService = (CustomerService) getServletContext().getAttribute("customerService");
    }
    
    /**
     *показ страницы профиля
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Получаем сессию false не создавать новую, если её нет
        HttpSession session = request.getSession(false);
        
        //  если сессии нет или пользователь не залогинен
        if (session == null || session.getAttribute("user") == null) {
            // на страницу входа
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        // объект юзера из сессии
        Customer user = (Customer) session.getAttribute("user");
        
        // все заказы юзера из бд
        List<Order> orders = orderService.getByCustomerId(user.getId());
        
        //  список заказов в шаблон
        request.setAttribute("orders", orders);

        // Если в URL есть ?orderCreated=true заказ только что создан
        if ("true".equals(request.getParameter("orderCreated"))) {
            request.setAttribute("orderCreated", true); // "Заказ успешно создан!"
        }
        
        // Если в URL есть ?deleted=true заказ только что удалён
        if ("true".equals(request.getParameter("deleted"))) {
            request.setAttribute("deleted", true); //  "Заказ удалён!"
        }
        
        // Если в URL есть ?error=delete при удалении произошла ошибка
        if ("delete".equals(request.getParameter("error"))) {
            request.setAttribute("errorDelete", true); //  "Не удалось удалить заказ"
        }
        
        // Если в URL есть ?profileUpdated=true профиль успешно обновлён
        if ("true".equals(request.getParameter("profileUpdated"))) {
            request.setAttribute("profileUpdated", true); // "Профиль успешно обновлён!"
            // Обновляем данные пользователя в сессии
            Customer updatedUser = customerService.getById(user.getId());
            if (updatedUser != null) {
                session.setAttribute("user", updatedUser);
            }
        }
        
        // Если в URL есть ?error=profile при обновлении профиля произошла ошибка
        if ("profile".equals(request.getParameter("error"))) {
            request.setAttribute("errorProfile", true); // "Не удалось обновить профиль"
        }
        
        // Если в URL есть ?error=deleteAccount при удалении аккаунта произошла ошибка
        if ("deleteAccount".equals(request.getParameter("error"))) {
            request.setAttribute("errorDeleteAccount", true); // "Не удалось удалить аккаунт"
        }
        
        request.setAttribute("contextPath", request.getContextPath());
        // Отображаем страницу профиля (шаблон profile.ftlh)
        request.getRequestDispatcher("/profile.ftlh").forward(request, response);
    }
    
    /**
     * Обрабатывает POST запрос на обновление профиля
     * Параметры: phone, address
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
        
        // Получаем параметры из формы
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        
        // Обновляем профиль через сервис
        Customer updatedCustomer = customerService.updateProfile(customerId, phone, address);
        
        if (updatedCustomer != null) {
            // Если обновление успешно - обновляем данные в сессии и перенаправляем на профиль
            session.setAttribute("user", updatedCustomer);
            // PRG паттерн - Post-Redirect-Get (предотвращает повторную отправку формы)
            response.sendRedirect(request.getContextPath() + "/profile?profileUpdated=true");
        } else {
            // Если обновление не удалось - перенаправляем на профиль с ошибкой
            response.sendRedirect(request.getContextPath() + "/profile?error=profile");
        }
    }
}
