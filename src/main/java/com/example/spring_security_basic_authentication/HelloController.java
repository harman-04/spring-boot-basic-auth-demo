// Package declaration → groups related classes together.
package com.example.spring_security_basic_authentication;

import org.springframework.web.bind.annotation.GetMapping;     // Annotation for mapping HTTP GET requests.
import org.springframework.web.bind.annotation.RestController; // Marks this class as a REST controller.

// @RestController → Marks this class as a REST controller.
// It tells Spring Boot: "This class will handle HTTP requests and return JSON/text responses."
@RestController
public class HelloController {

    // ================================
    // Endpoint: GET /hello
    // ================================
    // @GetMapping("/hello") → Maps HTTP GET requests to this method.
    // Example: GET http://localhost:8080/hello
    //
    // Return type: String → The response will be plain text.
    // Since Spring Security is enabled, you must authenticate with username/password
    // before accessing this endpoint.
    @GetMapping("/hello")
    public String hello() {
        // Returns a simple message after successful authentication.
        return "Welcome! You are successfully authenticated.";
    }
}