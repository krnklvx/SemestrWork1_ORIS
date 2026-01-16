package org.example.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Фильтр срабатывает ДО того как запрос попадёт в сервлет
 * Если пользователь не авторизован запрос не дойдёт до сервлета
 */
@WebFilter(urlPatterns = {"/profile", "/order", "/deleteOrder", "/deleteProfile", "/catalog"})

public class AuthFilter implements Filter {
    
    /**
     * Инициализация фильтра при запуске приложения
     */
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }
    

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        //приводим к http
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // Получаем сессию false не создавать новую, если её нет
        HttpSession session = httpRequest.getSession(false);
        

        // session != null  сессия существует
        // session.getAttribute("user") != null  в сессии есть объект пользователя
        boolean isLoggedIn = (session != null && session.getAttribute("user") != null);
        
        if (isLoggedIn) {
            // Пользователь авторизован пропускаем запрос дальше
            // chain.doFilter() передаёт запрос следующему фильтру
            chain.doFilter(request, response);
        } else {
            // Пользователь не авторизован перенаправляем на страницу входа
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login");
        }
    }

    @Override
    public void destroy() {
    }
}


