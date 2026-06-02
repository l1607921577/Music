package com.music.interceptor;

import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginIntercepter implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        Object consumer = request.getSession().getAttribute("consumer");
        if (consumer == null ){
            System.out.printf("请求被拦截");
            response.sendRedirect("/login");
            return false;
        }
        System.out.printf("拦截被放行");
        return true;
    }
}
