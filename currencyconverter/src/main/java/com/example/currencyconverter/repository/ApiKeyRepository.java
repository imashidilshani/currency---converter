package com.example.currencyconverter.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.currencyconverter.model.ApiKey;

@Repository
public interface ApiKeyRepository extends MongoRepository<ApiKey, String> {
   @Query("{ 'keyValue' : ?0 }")
   ApiKey findByKeyValue(String keyValue);
}