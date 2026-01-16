package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.model.Customer;
import org.example.service.OrderService;

import java.io.IOException;

/**
 * Сервлет для удаления заказов
 */

@WebServlet("/deleteOrder")
public class DeleteOrderServlet extends HttpServlet {
    
    private OrderService orderService;

    @Override
    public void init() throws ServletException {
        orderService = (OrderService) getServletContext().getAttribute("orderService");
    }
    
    /**
     * удаление заказа
     */

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Получаем сессию false = не создавать новую, если её нет
        HttpSession session = request.getSession(false);
        
        // если пользователь не залогинен отправляем на вход
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        //  объект юзера из сессии и его айди
        Customer user = (Customer) session.getAttribute("user");
        Long customerId = user.getId(); // айди
        
        // айди заказа из формы
        String orderIdParam = request.getParameter("orderId"); // Из <input type="hidden" name="orderId">
        
        // если нет айди заказа возвращаем на профиль
        if (orderIdParam == null || orderIdParam.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/profile");
            return;
        }
        
        try {
            Long orderId = Long.parseLong(orderIdParam);
            
            // Удаляем заказ через сервис
            boolean deleted = orderService.deleteOrder(orderId, customerId);
            
            if (deleted) {
                // Заказ успешно удалён
                // Перенаправляем deleted=true
                response.sendRedirect(request.getContextPath() + "/profile?deleted=true");
            } else {
                // Заказ не удалён
                // Перенаправляем error=delete
                response.sendRedirect(request.getContextPath() + "/profile?error=delete");
            }
            
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/profile");
        }
    }
}


