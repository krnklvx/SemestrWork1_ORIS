package org.example.service;

import org.example.dao.CakeDao;
import org.example.dao.OrderDao;
import org.example.model.Cake;
import org.example.model.Order;

import java.time.LocalDateTime;
import java.util.List;

public class OrderService {
    
    private OrderDao orderDao;
    private CakeDao cakeDao;
    
    public OrderService() {
        this.orderDao = new OrderDao();
        this.cakeDao = new CakeDao();
    }

    public Order createOrder(Long customerId, Long confectionerId, Long cakeId) {
        // инфо из бд
        Cake cake = cakeDao.findById(cakeId);
        
        // Если не найден заказ нельзя создать
        if (cake == null) {
            return null;
        }
        
        Order order = new Order();
        order.setCustomerId(customerId);
        order.setConfectionerId(confectionerId);
        order.setCakeId(cakeId);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("Новый");
        order.setTotalPrice(cake.getPrice());
        
        // Сохраняем
        return orderDao.save(order); // сохранённый заказ с айди
    }
    

    public List<Order> getByCustomerId(Long customerId) {
        return orderDao.findByCustomerId(customerId);
    }
    

    public boolean deleteOrder(Long orderId, Long customerId) {
        return orderDao.deleteByIdAndCustomerId(orderId, customerId);
    }
}
