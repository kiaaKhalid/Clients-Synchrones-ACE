package com.kiaa.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Main application class for the Client Service.
 * <p>
 * This microservice demonstrates three different approaches for making
 * synchronous
 * HTTP calls to other microservices:
 * <ul>
 * <li><b>RestTemplate</b> - Traditional Spring REST client</li>
 * <li><b>Feign</b> - Declarative REST client with annotation-based
 * configuration</li>
 * <li><b>WebClient</b> - Modern reactive client (used synchronously in this
 * case)</li>
 * </ul>
 * </p>
 * <p>
 * The service integrates with service discovery (Eureka or Consul) to
 * dynamically
 * locate and communicate with the vehicle service.
 * </p>
 * 
 * @author KiAA Khalid
 * @version 1.0
 * @since 2025-12-23
 */
@SpringBootApplication
@EnableFeignClients
public class ClientServiceApplication {

    /**
     * Main entry point for the Client Service application.
     * <p>
     * Initializes and starts the Spring Boot application with Feign clients
     * enabled.
     * The service will register with the configured discovery server and expose
     * endpoints demonstrating different HTTP client approaches.
     * </p>
     * 
     * @param args command-line arguments passed to the application
     */
    public static void main(String[] args) {
        SpringApplication.run(ClientServiceApplication.class, args);
    }
}
