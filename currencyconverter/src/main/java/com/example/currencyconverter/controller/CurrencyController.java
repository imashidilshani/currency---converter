package com.example.currencyconverter.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.currencyconverter.model.CurrencyLog;
import com.example.currencyconverter.service.CurrencyService;

@RestController
@RequestMapping("/api/currency")
@CrossOrigin(origins = "*")
public class CurrencyController {


    @Autowired
    private CurrencyService service;


    @PostMapping("/convert")
public ResponseEntity<?> convert(
        @RequestParam double amount,
        @RequestParam String from,
        @RequestParam String to
) {
    try {
        CurrencyLog result = service.convertCurrency(amount, from, to);
        return ResponseEntity.ok(result); 
    } catch (Exception e) {
        
        System.err.println("DEBUG ERROR: " + e.getMessage());
        return ResponseEntity.status(500).body("Error: " + e.getMessage());
    }
}


    @GetMapping("/history")
    public List<CurrencyLog> history() {

        return service.getHistory();

    }


    // Filter history by currency pair
    @GetMapping("/history/filter")
    public List<CurrencyLog> filterHistory(
            @RequestParam String from,
            @RequestParam String to
    ) {

        return service.filterHistory(from, to);

    }

}