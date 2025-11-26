package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.servlet.config.annotation.EnableWebMvc; 

@SpringBootApplication
@EnableWebMvc 
public class Application { 

    public static void main(String[] args) {
        // Class chính để chạy là Application.class
        SpringApplication.run(Application.class, args); 
    }
}