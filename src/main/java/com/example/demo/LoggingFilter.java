package com.example.demo;

import java.io.IOException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest; 
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class LoggingFilter extends OncePerRequestFilter {

    @Override 
    protected void doFilterInternal(HttpServletRequest request,
         HttpServletResponse response,
          FilterChain filterChain) throws ServletException, IOException {
       System.out.println("1.Filter Before: " + request.getRequestURI());

       if("true".equals(request.getParameter("block"))){
        response.setStatus(403);
        response.setContentType("text/plain");
         response.getWriter().write("Request blocked by filter");
         return;
       }
        filterChain.doFilter(request, response);

        System.out.println("3Filter After: " + request.getRequestURI());
    }
    
    
}
