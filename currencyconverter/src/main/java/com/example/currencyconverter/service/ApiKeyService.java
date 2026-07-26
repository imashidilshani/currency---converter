package com.example.currencyconverter.service;

import org.springframework.stereotype.Service;

@Service
public class ApiKeyService {

    public boolean isValidApiKey(String key) {
        if (key == null) {
            return false;
        }
      
        boolean exists = "test-new-key-123".equals(key.trim());
        System.out.println("DEBUG: Hardcoded Check for key: '" + key.trim() + "' | Result: " + exists);
        return exists;
    }
}