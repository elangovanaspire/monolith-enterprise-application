package com.mycompany.entapp.snowman;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@ComponentScan(basePackages = {"com.mycompany.entapp.snowman"})
public class EnterpriseApplication {

    public static void main(String[] args) {
        // Using pattern matching for instanceof (Java 16+)
        SpringApplication.run(EnterpriseApplication.class, args);
    }
}
