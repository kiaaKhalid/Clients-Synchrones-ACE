# Performance Optimization Guide

## JVM Tuning

### Recommended JVM Parameters

```bash
-Xms512m -Xmx1024m
-XX:+UseG1GC
-XX:MaxGCPauseMillis=200
-XX:+HeapDumpOnOutOfMemoryError
```

## Connection Pool Configuration

### RestTemplate
```java
@Bean
public RestTemplate restTemplate() {
    HttpComponentsClientHttpRequestFactory factory = 
        new HttpComponentsClientHttpRequestFactory();
    factory.setConnectTimeout(5000);
    factory.setReadTimeout(5000);
    return new RestTemplate(factory);
}
```

### WebClient
```java
@Bean
public WebClient.Builder webClientBuilder() {
    return WebClient.builder()
        .clientConnector(new ReactorClientHttpConnector(
            HttpClient.create()
                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 5000)
                .responseTimeout(Duration.ofSeconds(5))
        ));
}
```

## Caching Strategies

- Use Spring Cache for frequently accessed data
- Implement Redis for distributed caching
- Cache service discovery results locally

## Monitoring

### Metrics to Track
- Response time (P50, P95, P99)
- Throughput (requests/second)
- Error rate
- CPU and memory usage
- GC pause time

### Tools
- Spring Boot Actuator
- Prometheus + Grafana
- JMeter for load testing
- VisualVM for profiling

## Best Practices

1. **Use connection pooling** for all HTTP clients
2. **Set appropriate timeouts** to prevent hanging requests
3. **Implement circuit breakers** for resilience
4. **Enable caching** where appropriate
5. **Monitor continuously** in production
