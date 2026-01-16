package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.model.Customer;
import org.example.model.Order;
import org.example.service.OrderService;

import java.io.IOException;

/**
 * Сервлет для создания заказов
ъ */
@WebServlet("/order")
public class OrderServlet extends HttpServlet {
    
    private OrderService orderService;

    @Override
    public void init() throws ServletException {
        orderService = (OrderService) getServletContext().getAttribute("orderService");
    }
    
    /**
     * создание нового заказа
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Получаем сессию false = не создавать новую, если её нет
        HttpSession session = request.getSession(false);
        
        // если пользователь не залогинен -на вход
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        // объект /юзера из сессии и его айди
        Customer user = (Customer) session.getAttribute("user");
        Long customerId = user.getId();
        
        // айди торта и айди кондитера
        String cakeIdParam = request.getParameter("cakeId");        // айди торта из <input type="hidden" name="cakeId">
        String confectionerIdParam = request.getParameter("confectionerId"); // айди кондитера
        
        //если параметры не переданы - на список кондитеров
        if (cakeIdParam == null || confectionerIdParam == null) {
            response.sendRedirect(request.getContextPath() + "/confectioners");
            return;
        }
        
        try {
            Long cakeId = Long.parseLong(cakeIdParam);
            Long confectionerId = Long.parseLong(confectionerIdParam);
            
            // Создаём новый заказ через сервис
            // Сервис получит торт по айди возьмёт его цену и создаст запись в БД
            Order order = orderService.createOrder(customerId, confectionerId, cakeId);
            
            if (order != null) {
                // Заказ успешно создан
                // Используем PRG паттерн для защиты от повторной отправки формы
                // После редиректа браузер делает GET запрос а не POST
                response.sendRedirect(request.getContextPath() + "/profile?orderCreated=true");
            } else {
                // Заказ не создан
                // на каталог с сообщением об ошибке
                response.sendRedirect(request.getContextPath() + "/catalog?confectionerId=" + confectionerId + "&error=true");
            }
            
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/confectioners");
        }
    }
}


