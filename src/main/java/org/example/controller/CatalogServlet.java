package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.model.Cake;
import org.example.model.Confectioner;
import org.example.service.CakeService;
import org.example.service.ConfectionerService;

import java.io.IOException;
import java.util.List;

/**
 * Сервлет для отображения каталога тортов кондитера
 */
@WebServlet("/catalog")
public class CatalogServlet extends HttpServlet {
    
    private CakeService cakeService;
    private ConfectionerService confectionerService;
    

    @Override
    public void init() throws ServletException {
        cakeService = (CakeService) getServletContext().getAttribute("cakeService");
        confectionerService = (ConfectionerService) getServletContext().getAttribute("confectionerService");
    }
    
    /**
     *  показ каталога тортов кондитера
     *  открывает /catalog?confectionerId=1
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Получаем айди кондитера из ?confectionerId=1
        String confectionerIdParam = request.getParameter("confectionerId");
        
        //  если параметр не передан или пустой на список кондитеров
        if (confectionerIdParam == null || confectionerIdParam.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/confectioners");
            return;
        }
        
        try {
            Long confectionerId = Long.parseLong(confectionerIdParam);
            
            //информацию о кондитере из бд
            Confectioner confectioner = confectionerService.getById(confectionerId);
            
            // Если кондитер не найден на список кондитеров
            if (confectioner == null) {
                response.sendRedirect(request.getContextPath() + "/confectioners");
                return;
            }
            
            // все торты этого кондитера
            List<Cake> cakes = cakeService.getByConfectionerId(confectionerId);
            
            //  данные в шаблон
            request.setAttribute("confectioner", confectioner);
            request.setAttribute("cakes", cakes);
            
            // Проверяем параметр error в URL
            if ("true".equals(request.getParameter("error"))) {
                request.setAttribute("errorOrder", true); // "Ошибка при создании заказа"
            }
            
            request.setAttribute("contextPath", request.getContextPath());
            // Отображаем страницу каталога
            request.getRequestDispatcher("/catalog.ftlh").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/confectioners");
        }
    }
}
