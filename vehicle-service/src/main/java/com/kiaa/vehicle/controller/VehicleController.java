package com.kiaa.vehicle.controller;

import com.kiaa.vehicle.model.Vehicle;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for vehicle-related operations.
 * <p>
 * This controller exposes endpoints to retrieve vehicle information based on
 * client identifiers.
 * It includes a simulated delay to mimic real-world database or external
 * service calls,
 * which is useful for performance testing and comparing different HTTP client
 * implementations.
 * </p>
 * 
 * @author KiAA Khalid
 * @version 1.0
 * @since 2025-12-23
 */
@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    /**
     * Retrieves vehicle information for a specific client.
     * <p>
     * This endpoint simulates a 50ms processing delay to represent realistic
     * database queries or external API calls. This delay is intentional for
     * performance testing purposes when comparing RestTemplate, Feign, and
     * WebClient.
     * </p>
     * <p>
     * In a production environment, this would typically query a database or
     * external service to retrieve actual vehicle data.
     * </p>
     * 
     * @param clientId the unique identifier of the client whose vehicle is
     *                 requested
     * @return a {@link Vehicle} object containing the vehicle information
     */
    @GetMapping("/byClient/{clientId}")
    public Vehicle getVehicleByClientId(@PathVariable Long clientId) {
        // Simulate processing delay (database query, external API call, etc.)
        try {
            Thread.sleep(50);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread was interrupted during processing", exception);
        }

        // Return mock vehicle data
        // In production, this would be retrieved from a database
        return new Vehicle(10L, "Toyota", "Yaris", clientId);
    }
}
