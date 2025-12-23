package com.kiaa.vehicle.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a vehicle entity with its basic attributes.
 * <p>
 * This class encapsulates vehicle information including unique identifier,
 * brand, model, and the associated client identifier. It uses Lombok
 * annotations
 * to automatically generate getters, setters, constructors, and other
 * boilerplate code.
 * </p>
 * 
 * @author KiAA Khalid
 * @version 1.0
 * @since 2025-12-23
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Vehicle {

    /**
     * Unique identifier for the vehicle.
     */
    private Long vehicleId;

    /**
     * Brand or manufacturer of the vehicle (e.g., Toyota, Honda, BMW).
     */
    private String brand;

    /**
     * Model name of the vehicle (e.g., Camry, Civic, X5).
     */
    private String model;

    /**
     * Identifier of the client who owns this vehicle.
     */
    private Long clientId;
}
