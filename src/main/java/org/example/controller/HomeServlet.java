package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Сервлет главной страницы
 */
@WebServlet("")
public class HomeServlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Передаём contextPath в шаблон для правильных ссылок
        request.setAttribute("contextPath", request.getContextPath());
        
        // Если в URL есть ?accountDeleted=true - аккаунт был удалён
        if ("true".equals(request.getParameter("accountDeleted"))) {
            request.setAttribute("accountDeleted", true);
        }
        
        // forward обработать шаблон и отправить HTML в браузер
        request.getRequestDispatcher("/home.ftlh").forward(request, response);
    }
}
