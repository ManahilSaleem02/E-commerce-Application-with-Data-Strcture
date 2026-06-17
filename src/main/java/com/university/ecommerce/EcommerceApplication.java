package com.university.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * EcommerceApplication
 * ============================================================
 * This is the STARTING POINT of the whole program.
 *
 * The main() method launches Spring Boot, which:
 *   1. Starts a built-in web server (Tomcat) on port 8080.
 *   2. Creates the EcommerceService (which loads sample data).
 *   3. Serves the web pages found in src/main/resources/static.
 *
 * To run:  mvn spring-boot:run
 * Then open: http://localhost:8080
 */
@SpringBootApplication
public class EcommerceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcommerceApplication.class, args);
        System.out.println("\n========================================");
        System.out.println(" E-Commerce DS Platform is running!");
        System.out.println(" Open http://localhost:8080 in your browser");
        System.out.println("========================================\n");
    }
}
