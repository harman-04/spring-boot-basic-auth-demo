// Package declaration → groups related classes together.
package com.example.spring_security_basic_authentication;

import org.springframework.boot.SpringApplication;             // Provides a way to launch the Spring Boot application.
import org.springframework.boot.autoconfigure.SpringBootApplication; // Marks this class as the main Spring Boot app.

// @SpringBootApplication → This is a special annotation that combines three important features:
// 1. @Configuration → Allows defining beans and configuration inside this class.
// 2. @EnableAutoConfiguration → Automatically configures Spring Boot based on dependencies (e.g., Web, Security).
// 3. @ComponentScan → Automatically scans the package and sub-packages for Spring components (@RestController, etc.).
@SpringBootApplication
public class SpringSecurityBasicAuthenticationApplication {

    // main() method → Entry point of the Spring Boot application.
    // When you run this method, Spring Boot starts:
    // - Creates an application context (Spring container).
    // - Configures beans (controllers, services, repositories, etc.).
    // - Starts an embedded server (like Tomcat).
    // - Applies Spring Security configuration (basic authentication).
    public static void main(String[] args) {
        SpringApplication.run(SpringSecurityBasicAuthenticationApplication.class, args);
    }
}