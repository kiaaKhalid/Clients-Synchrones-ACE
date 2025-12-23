# Troubleshooting Guide

## Common Issues

### Services Not Starting

**Problem:** Service fails to start with port already in use error.

**Solution:**
```bash
# Find process using the port
lsof -i :8761  # For discovery service
lsof -i :8080  # For client service
lsof -i :8081  # For vehicle service

# Kill the process
kill -9 <PID>
```

### Service Not Registering with Eureka

**Problem:** Service starts but doesn't appear in Eureka dashboard.

**Checklist:**
1. Verify Eureka server is running
2. Check `eureka.client.serviceUrl.defaultZone` configuration
3. Wait 30-40 seconds for registration
4. Check application logs for errors
5. Verify network connectivity

**Solution:**
```bash
# Check Eureka apps
curl http://localhost:8761/eureka/apps

# Verify service configuration
cat client-service/src/main/resources/application.yml
```

### Connection Refused Errors

**Problem:** Client service cannot connect to vehicle service.

**Possible Causes:**
1. Services started in wrong order
2. Vehicle service not registered yet
3. Network issues
4. Incorrect service name

**Solution:**
```bash
# Restart services in correct order
1. Start discovery-service
2. Wait 10 seconds
3. Start vehicle-service
4. Wait 10 seconds
5. Start client-service
```

### High Memory Usage

**Problem:** Service consuming too much memory.

**Solution:**
```bash
# Limit JVM heap size
export MAVEN_OPTS="-Xms256m -Xmx512m"
mvn spring-boot:run
```

### Slow Response Times

**Problem:** API responses are slower than expected.

**Checklist:**
1. Check if discovery service is healthy
2. Verify network latency
3. Monitor CPU usage
4. Check for memory pressure
5. Review application logs

**Solution:**
```bash
# Monitor service health
curl http://localhost:8080/actuator/health

# Check metrics
curl http://localhost:8080/actuator/metrics

# View logs
tail -f logs/application.log
```

## Docker Issues

### Container Won't Start

**Problem:** Docker container exits immediately.

**Solution:**
```bash
# Check container logs
docker-compose logs discovery-service

# Rebuild image
docker-compose build --no-cache discovery-service

# Restart container
docker-compose up -d discovery-service
```

### Network Issues Between Containers

**Problem:** Containers can't communicate.

**Solution:**
```bash
# Check network
docker network ls
docker network inspect microservices-network

# Verify DNS resolution
docker-compose exec client-service ping vehicle-service
```

## Performance Issues

### JMeter Tests Failing

**Problem:** High error rate in JMeter tests.

**Checklist:**
1. Reduce thread count
2. Increase ramp-up time
3. Check service logs for errors
4. Verify sufficient system resources

**Solution:**
```bash
# Monitor system resources
top
htop

# Check service logs
tail -f */logs/application.log
```

## Getting Help

If you can't resolve the issue:

1. Check application logs
2. Review configuration files
3. Consult documentation
4. Contact: kiaa.khalid@example.com
