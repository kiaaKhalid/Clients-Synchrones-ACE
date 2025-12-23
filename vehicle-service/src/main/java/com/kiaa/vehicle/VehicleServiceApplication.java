package com.kiaa.vehicle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for the Vehicle Service.
 * <p>
 * This microservice provides vehicle information and registers itself with the
 * discovery service (Eureka or Consul). It exposes REST endpoints to retrieve
 * vehicle data based on client identifiers.
 * </p>
 * <p>
 * The service supports both Eureka and Consul service discovery through Maven
 * profiles.
 * </p>
 * 
 * @author KiAA Khalid
 * @version 1.0
 * @since 2025-12-23
 */
@SpringBootApplication
public class VehicleServiceApplication {

    /**
     * Main entry point for the Vehicle Service application.
     * <p>
     * Initializes and starts the Spring Boot application. The service will register
     * with the configured discovery server and expose vehicle-related endpoints.
     * </p>
     * 
     * @param args command-line arguments passed to the application
     */
    public static void main(String[] args) {
        SpringApplication.run(VehicleServiceApplication.class, args);
    }
}
