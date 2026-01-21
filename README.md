# Spring Security: Basic Authentication Demo

This project is a simple Spring Boot application that demonstrates how to implement **Basic Authentication**. It uses Spring Security to protect a REST endpoint, requiring a username and password defined in the application configuration.

---

##  Features

* **REST Endpoint:** A simple `/hello` greeting.
* **Security:** Basic Authentication enabled.
* **Configurable Credentials:** Username and password managed via `application.properties`.

---

##  Tech Stack

* **Java 25** (JDK 25)
* **Spring Boot 4.0.1**
* **Spring Security**
* **Maven**

---

##  Project Structure



* **`HelloController.java`**: Contains the protected REST endpoint.
* **`SpringSecurityBasicAuthenticationApplication.java`**: The main entry point.
* **`application.properties`**: Configuration for security credentials.

---

##  Configuration

The application uses the following credentials for authentication, defined in `src/main/resources/application.properties`:

```properties
spring.security.user.name=admin
spring.security.user.password=admin123