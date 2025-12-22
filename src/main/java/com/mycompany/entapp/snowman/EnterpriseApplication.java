package com.mycompany.entapp.snowman;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@ComponentScan(basePackages = "com.mycompany.entapp.snowman")
public class EnterpriseApplication {

    public static void main(String[] args) {
        SpringApplication.run(EnterpriseApplication.class, args);
    }

    // Use record for simple data classes where applicable
    public record ApplicationStartupTask() implements Runnable {
        @Override
        public void run() {
            // Startup initialization logic
            System.out.println("Enterprise Application started successfully.");
        }
    }
}
