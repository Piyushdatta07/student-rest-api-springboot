package com.piyush.studentapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Student REST API - Built by Akula Piyush Datta
 * Demonstrates: Spring Boot, REST, JPA, H2 Database
 * Endpoints: GET, POST, PUT, DELETE for Student entity
 */
@SpringBootApplication
public class StudentApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(StudentApiApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("  Student REST API is running!");
        System.out.println("  URL: http://localhost:8080/api/students");
        System.out.println("  H2 Console: http://localhost:8080/h2-console");
        System.out.println("========================================\n");
    }
}
