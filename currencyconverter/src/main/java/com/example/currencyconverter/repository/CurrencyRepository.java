package com.example.currencyconverter.repository;

import com.example.currencyconverter.model.CurrencyLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface CurrencyRepository extends MongoRepository<CurrencyLog, String> {


    // Latest conversions first
    List<CurrencyLog> findAllByOrderByTimestampDesc();



    // Filter by currency pair
    List<CurrencyLog> findByFromCurrencyAndToCurrency(
            String fromCurrency,
            String toCurrency
    );


}