# Frequently Asked Questions

## General Questions

### Q: Which HTTP client should I use?
**A:** It depends on your use case:
- **WebClient**: Best for performance and modern applications
- **Feign**: Best for simplicity and maintainability
- **RestTemplate**: Only for legacy applications (deprecated)

### Q: What's the difference between Eureka and Consul?
**A:** 
- **Eureka**: AP (Availability, Partition tolerance), better performance
- **Consul**: CP (Consistency, Partition tolerance), better consistency

### Q: How do I switch between Eureka and Consul?
**A:** Use Maven profiles:
```bash
# Eureka (default)
mvn spring-boot:run

# Consul
mvn spring-boot:run -Dspring-boot.run.profiles=consul
```

## Performance Questions

### Q: Why is WebClient faster than RestTemplate?
**A:** WebClient uses a non-blocking, reactive architecture that handles concurrency more efficiently.

### Q: What's the overhead of using Feign?
**A:** Minimal - about 2-5% compared to direct RestTemplate calls, but with much cleaner code.

## Troubleshooting

### Q: Services aren't registering with Eureka
**A:** Check:
1. Eureka server is running on port 8761
2. Services have correct eureka.client.serviceUrl.defaultZone
3. Wait 30-40 seconds for registration to complete

### Q: Getting connection refused errors
**A:** Ensure services are started in the correct order:
1. Discovery Service (Eureka)
2. Vehicle Service
3. Client Service

## Contact

For more questions: kiaa.khalid@example.com
