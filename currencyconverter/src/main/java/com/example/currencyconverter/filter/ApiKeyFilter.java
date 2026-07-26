package com.example.currencyconverter.filter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.currencyconverter.service.ApiKeyService;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class ApiKeyFilter implements Filter {

    @Autowired
    private ApiKeyService apiKeyService;

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

       
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "X-API-KEY, Content-Type, Authorization");

       
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            response.setStatus(HttpServletResponse.SC_OK);
            return;
        }

        
        String requestApiKey = request.getHeader("X-API-KEY");
        if (requestApiKey == null || requestApiKey.isEmpty()) {
            requestApiKey = request.getHeader("x-api-key");
        }

        
        System.out.println("DEBUG: Incoming Request URI: " + request.getRequestURI());
        System.out.println("DEBUG: Received API Key: " + requestApiKey);

        if (requestApiKey == null || !apiKeyService.isValidApiKey(requestApiKey.trim())) {
            System.out.println("DEBUG: Unauthorized access attempt!");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("text/plain");
            response.getWriter().write("Invalid or Missing API Key");
            return;
        }

        chain.doFilter(req, res);
    }
}