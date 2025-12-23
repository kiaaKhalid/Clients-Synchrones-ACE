package com.kiaa.client.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Feign client interface for communicating with the Vehicle Service.
 * <p>
 * Feign is a declarative REST client that simplifies HTTP API calls by using
 * annotations to define the API contract. The {@code @FeignClient} annotation
 * automatically integrates with service discovery, enabling dynamic service
 * location
 * and load balancing without manual configuration.
 * </p>
 * <p>
 * This interface defines the contract for retrieving vehicle information from
 * the vehicle-service microservice. Feign will automatically implement this
 * interface
 * at runtime, handling all the HTTP communication details.
 * </p>
 * 
 * @author KiAA Khalid
 * @version 1.0
 * @since 2025-12-23
 */
@FeignClient(name = "vehicle-service")
public interface VehicleFeignClient {

    /**
     * Retrieves vehicle information for a specific client using Feign.
     * <p>
     * This method declaration is automatically implemented by Feign at runtime.
     * It will make a GET request to the vehicle-service's endpoint and deserialize
     * the response into the specified return type.
     * </p>
     * <p>
     * The service name "vehicle-service" is resolved through the discovery server
     * (Eureka or Consul), and Feign handles load balancing automatically if
     * multiple
     * instances are available.
     * </p>
     * 
     * @param clientId the unique identifier of the client whose vehicle is
     *                 requested
     * @return the vehicle information as a generic Object (could be typed as
     *         Vehicle in production)
     */
    @GetMapping("/api/vehicles/byClient/{clientId}")
    Object getVehicleByClientId(@PathVariable("clientId") Long clientId);
}
