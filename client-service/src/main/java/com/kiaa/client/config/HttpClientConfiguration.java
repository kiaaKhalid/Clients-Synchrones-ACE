package com.kiaa.client.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuration class for HTTP client beans.
 * <p>
 * This configuration provides load-balanced HTTP clients for communicating with
 * other microservices through the service discovery mechanism. The
 * {@code @LoadBalanced}
 * annotation enables client-side load balancing, allowing service names to be
 * used
 * instead of hardcoded URLs.
 * </p>
 * 
 * @author KiAA Khalid
 * @version 1.0
 * @since 2025-12-23
 */
@Configuration
public class HttpClientConfiguration {

    /**
     * Creates a load-balanced RestTemplate bean.
     * <p>
     * RestTemplate is the traditional Spring HTTP client. The {@code @LoadBalanced}
     * annotation integrates it with the service discovery client (Eureka or
     * Consul),
     * enabling automatic service resolution and client-side load balancing.
     * </p>
     * <p>
     * Example usage:
     * {@code restTemplate.getForObject("http://vehicle-service/api/vehicles/1", Vehicle.class)}
     * </p>
     * 
     * @return a configured RestTemplate instance with load balancing enabled
     */
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    /**
     * Creates a load-balanced WebClient builder bean.
     * <p>
     * WebClient is the modern, reactive HTTP client introduced in Spring 5.
     * While it's designed for reactive programming, it can also be used
     * synchronously
     * by calling {@code block()} on the returned Mono/Flux. The
     * {@code @LoadBalanced}
     * annotation provides the same service discovery integration as RestTemplate.
     * </p>
     * <p>
     * Example usage:
     * 
     * <pre>
     * webClientBuilder.build()
     *         .get()
     *         .uri("http://vehicle-service/api/vehicles/1")
     *         .retrieve()
     *         .bodyToMono(Vehicle.class)
     *         .block();
     * </pre>
     * </p>
     * 
     * @return a configured WebClient.Builder instance with load balancing enabled
     */
    @Bean
    @LoadBalanced
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}
