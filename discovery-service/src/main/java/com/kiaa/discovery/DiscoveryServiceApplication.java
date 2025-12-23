package com.kiaa.discovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Main application class for the Discovery Service using Netflix Eureka.
 * <p>
 * This service acts as a service registry where microservices can register
 * themselves
 * and discover other services. It provides service discovery capabilities for
 * the
 * microservices architecture, enabling dynamic service location and load
 * balancing.
 * </p>
 * 
 * @author KiAA Khalid
 * @version 1.0
 * @since 2025-12-23
 */
@SpringBootApplication
@EnableEurekaServer
public class DiscoveryServiceApplication {

    /**
     * Main entry point for the Discovery Service application.
     * <p>
     * Initializes and starts the Spring Boot application with Eureka Server
     * enabled.
     * The server will listen on the port configured in application.yml (default:
     * 8761).
     * </p>
     * 
     * @param args command-line arguments passed to the application
     */
    public static void main(String[] args) {
        SpringApplication.run(DiscoveryServiceApplication.class, args);
    }
}
