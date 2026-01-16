package org.example.listener;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import org.example.service.CakeService;
import org.example.service.ConfectionerService;
import org.example.service.CustomerService;
import org.example.service.OrderService;

/**
 * инициализирует сервисы при запуске приложения
 * срабатывает один раз при старте и при остановке
 * тоесть сервлеты не создают сервисы каждый раз а здесть создатся они один раз и используются
 */
@WebListener
public class AppContextListener implements ServletContextListener {
    

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        // ServletContext общий контекст доступен всем сервлетам и фильтрам
        ServletContext context = sce.getServletContext();
        
        // Создаём экземпляры всех сервисов
        // Сервисы создаются один раз при запуске и используются всеми запросами
        CustomerService customerService = new CustomerService();
        ConfectionerService confectionerService = new ConfectionerService();
        CakeService cakeService = new CakeService();
        OrderService orderService = new OrderService();

        // сервисы в ServletContext под именами
        // Сервлеты будут получать их через getServletContext().getAttribute("customerService")
        context.setAttribute("customerService", customerService);
        context.setAttribute("confectionerService", confectionerService);
        context.setAttribute("cakeService", cakeService);
        context.setAttribute("orderService", orderService);
        
        // успешная инициализация
        System.out.println("CakeShop: Сервисы инициализированы");
    }
    

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("CakeShop: Приложение остановлено");
    }
}
