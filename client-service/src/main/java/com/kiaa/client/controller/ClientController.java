package com.kiaa.client.controller;

import com.kiaa.client.feign.VehicleFeignClient;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * REST controller demonstrating three different HTTP client approaches.
 * <p>
 * This controller provides three endpoints, each using a different HTTP client
 * to communicate with the vehicle-service:
 * <ul>
 * <li><b>RestTemplate</b> - Traditional, blocking HTTP client</li>
 * <li><b>Feign</b> - Declarative REST client with minimal boilerplate</li>
 * <li><b>WebClient</b> - Modern reactive client (used synchronously here)</li>
 * </ul>
 * </p>
 * <p>
 * All three approaches are integrated with service discovery (Eureka or Consul)
 * for dynamic service location and client-side load balancing. This allows for
 * performance comparison and demonstrates different architectural patterns.
 * </p>
 * 
 * @author KiAA Khalid
 * @version 1.0
 * @since 2025-12-23
 */
@RestController
@RequestMapping("/api/clients")
@AllArgsConstructor
public class ClientController {

    /**
     * RestTemplate instance configured with load balancing.
     */
    private final RestTemplate restTemplate;

    /**
     * Feign client interface for vehicle service communication.
     */
    private final VehicleFeignClient vehicleFeignClient;

    /**
     * WebClient builder configured with load balancing.
     */
    private final WebClient.Builder webClientBuilder;

    /**
     * Retrieves vehicle information using RestTemplate.
     * <p>
     * RestTemplate is the traditional Spring HTTP client. It's simple and
     * straightforward,
     * but considered somewhat legacy in favor of more modern alternatives. This
     * approach
     * uses blocking I/O and is easy to understand for developers familiar with
     * traditional
     * Spring applications.
     * </p>
     * <p>
     * <b>Pros:</b> Simple, well-documented, widely used<br>
     * <b>Cons:</b> Blocking, less flexible than modern alternatives, in maintenance
     * mode
     * </p>
     * 
     * @param clientId the unique identifier of the client whose vehicle is
     *                 requested
     * @return vehicle information retrieved from the vehicle-service
     */
    @GetMapping("/{clientId}/vehicle/rest")
    public Object getVehicleUsingRestTemplate(@PathVariable Long clientId) {
        String serviceUrl = "http://vehicle-service/api/vehicles/byClient/" + clientId;
        return restTemplate.getForObject(serviceUrl, Object.class);
    }

    /**
     * Retrieves vehicle information using Feign.
     * <p>
     * Feign is a declarative REST client that reduces boilerplate code
     * significantly.
     * Instead of manually constructing HTTP requests, you define an interface with
     * annotations, and Feign generates the implementation automatically. This
     * approach
     * is particularly useful for microservices architectures with many
     * inter-service calls.
     * </p>
     * <p>
     * <b>Pros:</b> Declarative, minimal boilerplate, excellent for
     * microservices<br>
     * <b>Cons:</b> Additional dependency, learning curve for configuration
     * </p>
     * 
     * @param clientId the unique identifier of the client whose vehicle is
     *                 requested
     * @return vehicle information retrieved from the vehicle-service
     */
    @GetMapping("/{clientId}/vehicle/feign")
    public Object getVehicleUsingFeign(@PathVariable Long clientId) {
        return vehicleFeignClient.getVehicleByClientId(clientId);
    }

    /**
     * Retrieves vehicle information using WebClient (synchronously).
     * <p>
     * WebClient is the modern, reactive HTTP client introduced in Spring 5 as part
     * of
     * Spring WebFlux. While designed for reactive programming, it can be used
     * synchronously
     * by calling {@code block()} on the returned Mono. This approach is more
     * flexible and
     * performant than RestTemplate, and is the recommended choice for new
     * applications.
     * </p>
     * <p>
     * <b>Pros:</b> Modern, flexible, supports both sync and async, better
     * performance<br>
     * <b>Cons:</b> More complex API, requires understanding of reactive concepts
     * </p>
     * 
     * @param clientId the unique identifier of the client whose vehicle is
     *                 requested
     * @return vehicle information retrieved from the vehicle-service
     */
    @GetMapping("/{clientId}/vehicle/webclient")
    public Object getVehicleUsingWebClient(@PathVariable Long clientId) {
        String serviceUrl = "http://vehicle-service/api/vehicles/byClient/" + clientId;

        return webClientBuilder.build()
                .get()
                .uri(serviceUrl)
                .retrieve()
                .bodyToMono(Object.class)
                .block(); // Blocking call to make it synchronous
    }
}
