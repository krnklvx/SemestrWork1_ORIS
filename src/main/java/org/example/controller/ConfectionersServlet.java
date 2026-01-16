package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.model.Confectioner;
import org.example.service.ConfectionerService;

import java.io.IOException;
import java.util.List;

/**
 * Сервлет для отображения списка кондитеров
 */
@WebServlet("/confectioners")
public class ConfectionersServlet extends HttpServlet {
    
    private ConfectionerService confectionerService;

    @Override
    public void init() throws ServletException {
        confectionerService = (ConfectionerService) getServletContext().getAttribute("confectionerService");
    }
    
    /**
     * показ списка кондитеров
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Получаем всех кондитеров из бд отсортированных по рейтингу
        List<Confectioner> confectioners = confectionerService.getAll();
        
        // Передаём список кондитеров в шаблон
        request.setAttribute("confectioners", confectioners);
        request.setAttribute("contextPath", request.getContextPath());
        
        // Отображаем страницу со списком кондитеров
        request.getRequestDispatcher("/confectioners.ftlh").forward(request, response);
    }
}
