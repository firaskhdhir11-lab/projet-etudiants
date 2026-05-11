package org.example.apispringboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "org.example.apispringboot")
public class ApiSpringBootApplication {
    public static void main(String[] args) {
        SpringApplication.run(ApiSpringBootApplication.class, args);
    }
}