package com.example.currencyconverter.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.currencyconverter.model.CurrencyLog;
import com.example.currencyconverter.repository.CurrencyRepository;

@Service
public class CurrencyService {

    @Autowired
    private CurrencyRepository repository;

    public CurrencyLog convertCurrency(double amount, String fromCurrency, String toCurrency) {
        double rate = getExchangeRate(fromCurrency, toCurrency);
        double convertedAmount = amount * rate;

        CurrencyLog log = new CurrencyLog();
        log.setAmount(amount);
        log.setFromCurrency(fromCurrency.toUpperCase());
        log.setToCurrency(toCurrency.toUpperCase());
        log.setExchangeRate(rate);
        log.setConvertedAmount(convertedAmount);
        log.setTimestamp(LocalDateTime.now());

        System.out.println("DEBUG: Trying to save: " + log); 

        try {
            CurrencyLog saved = repository.save(log);
            System.out.println("DEBUG: Successfully saved! ID: " + saved.getId());
            return saved;
        } catch (Exception e) {
            System.err.println("DEBUG ERROR: Failed to save to DB! " + e.getMessage());
            throw e;
        }
    }

    public List<CurrencyLog> getHistory() {
        return repository.findAllByOrderByTimestampDesc();
    }

    public List<CurrencyLog> filterHistory(String from, String to) {
        return repository.findByFromCurrencyAndToCurrency(from.toUpperCase(), to.toUpperCase());
    }

    private double getExchangeRate(String from, String to) {
        from = from.toUpperCase();
        to = to.toUpperCase();
        if (from.equals(to)) return 1.0;
        if (from.equals("USD") && to.equals("LKR")) return 300.0;
        if (from.equals("LKR") && to.equals("USD")) return 1.0 / 300.0;
        if (from.equals("EUR") && to.equals("LKR")) return 350.0;
        if (from.equals("LKR") && to.equals("EUR")) return 1.0 / 350.0;
        if (from.equals("USD") && to.equals("EUR")) return 0.92;
        if (from.equals("EUR") && to.equals("USD")) return 1.09;
        throw new IllegalArgumentException("Unsupported currency conversion");
    }
}