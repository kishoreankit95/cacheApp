package com.cache.redisApp.controller;

import com.cache.redisApp.service.CacheService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CacheController {

    @Autowired
    private CacheService cacheService;

    @GetMapping("/test")
    public String test(){
        return cacheService.getData();
    }

}
