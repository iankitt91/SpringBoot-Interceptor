package org.example.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;


@Component
public class LoggingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response,Object handler){
        System.out.println("pre handle called");
        System.out.println("Incomming request");
        System.out.println("HTTP method: " + request.getMethod());
        System.out.println("Request URI: " + request.getRequestURI());
        System.out.println("Request parameters: " + request.getQueryString());
        System.out.println("Client IP: " + request.getRemoteAddr());

        if(handler instanceof HandlerMethod handlerMethod){
            System.out.println("Controller name: " + handlerMethod.getBeanType().getName());
            System.out.println("Controller method: " + handlerMethod.getMethod().getName());
        }
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,ModelAndView modelAndView){
        System.out.println("post handle called");
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,Exception exception) throws Exception{
        System.out.println("after completion called");
        System.out.println("Response status: " + response.getStatus());
    }
}
