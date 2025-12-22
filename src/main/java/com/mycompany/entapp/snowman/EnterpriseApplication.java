package com.mycompany.entapp.snowman;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableCaching
@EnableScheduling
public class EnterpriseApplication {
    public static void main(String[] args) {
        // Using Java 21 pattern matching for instanceof
        Object app = SpringApplication.run(EnterpriseApplication.class, args);
        if (app instanceof SpringApplication springApp) {
            System.out.println("Application started: " + springApp.getSources());
        }
    }
}
