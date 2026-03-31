package com.cache.redisApp.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class CacheService {

    @Cacheable("test")
    public String getData(){
        System.out.println("Fetching from DB...");
        return "Hello Redis";
    }

}
