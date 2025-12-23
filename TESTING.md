# Testing Guide

## Unit Testing

### Example Test for VehicleController

```java
@SpringBootTest
class VehicleControllerTest {
    
    @Autowired
    private VehicleController controller;
    
    @Test
    void testGetVehicleByClientId() {
        Vehicle vehicle = controller.getVehicleByClientId(1L);
        assertNotNull(vehicle);
        assertEquals(1L, vehicle.getClientId());
    }
}
```

## Integration Testing

### Testing with Eureka

1. Start Eureka server
2. Start vehicle service
3. Wait for registration
4. Test client service endpoints

### Testing with Consul

```bash
# Start Consul
consul agent -dev

# Run tests with Consul profile
mvn test -Dspring.profiles.active=consul
```

## Performance Testing

### JMeter Test Plan

1. Open test_plan.jmx in JMeter
2. Configure thread groups:
   - Number of threads: 100
   - Ramp-up period: 10s
   - Loop count: 100
3. Run test
4. Analyze results

### Load Testing Scenarios

- **Light load**: 10 concurrent users
- **Medium load**: 50 concurrent users
- **Heavy load**: 100 concurrent users
- **Stress test**: 500 concurrent users

## Resilience Testing

### Chaos Engineering

1. **Service failure**: Stop vehicle service during load test
2. **Discovery failure**: Stop Eureka during operation
3. **Network latency**: Introduce artificial delays
4. **Resource exhaustion**: Limit memory/CPU

## Continuous Integration

### GitHub Actions Example

```yaml
name: CI
on: [push, pull_request]
jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - uses: actions/setup-java@v2
        with:
          java-version: '17'
      - run: mvn clean test
```
