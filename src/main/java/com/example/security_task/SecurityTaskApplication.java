package com.example.security_task;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class SecurityTaskApplication {

    public static void main(String[] args) {

        SpringApplication.run(SecurityTaskApplication.class, args);
    }

}
