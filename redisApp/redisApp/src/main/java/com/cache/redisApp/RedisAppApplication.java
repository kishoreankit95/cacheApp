package com.cache.redisApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableCaching
public class RedisAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(RedisAppApplication.class, args);
	}

}
