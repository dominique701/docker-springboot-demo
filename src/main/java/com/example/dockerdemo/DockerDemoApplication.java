package com.example.dockerdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DockerDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DockerDemoApplication.class, args);
    }

    @GetMapping("/")
    public String hello() {
        return "Hello, World! Bienvenue dans votre application Spring Boot avec Docker!";
    }
    
    @GetMapping("/health")
    public String health() {
        return "Application is running!";
    }
}