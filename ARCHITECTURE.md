# Architecture Documentation

## System Overview

This project demonstrates a microservices architecture with three main components:

1. **Discovery Service**: Service registry using Netflix Eureka
2. **Vehicle Service**: Data provider microservice
3. **Client Service**: Consumer demonstrating three HTTP client approaches

## Component Details

### Discovery Service
- **Technology**: Netflix Eureka Server
- **Port**: 8761
- **Purpose**: Service registration and discovery
- **Key Features**:
  - Self-preservation mode
  - Peer awareness (can be clustered)
  - REST-based service registry

### Vehicle Service
- **Port**: 8081
- **Endpoints**: `/api/vehicles/byClient/{clientId}`
- **Purpose**: Provide vehicle data
- **Key Features**:
  - Simulated 50ms processing delay
  - Registers with discovery service
  - Supports both Eureka and Consul

### Client Service
- **Port**: 8080
- **Endpoints**:
  - `/api/clients/{id}/vehicle/rest` - RestTemplate
  - `/api/clients/{id}/vehicle/feign` - Feign
  - `/api/clients/{id}/vehicle/webclient` - WebClient
- **Purpose**: Demonstrate HTTP client approaches
- **Key Features**:
  - Load-balanced HTTP clients
  - Service discovery integration
  - Performance comparison capabilities

## Communication Flow

```
Client Request → Client Service → Discovery Service (lookup) → Vehicle Service → Response
```

## Technology Stack

- **Java**: 17
- **Spring Boot**: 3.2.3
- **Spring Cloud**: 2023.0.0
- **Build Tool**: Maven
- **Service Discovery**: Eureka / Consul

## Deployment Options

1. **Local Development**: Run each service with Maven
2. **Docker**: Use docker-compose for containerized deployment
3. **Kubernetes**: Can be deployed to K8s cluster (configuration not included)

## Scalability

- All services can be scaled horizontally
- Load balancing handled by discovery service
- Stateless design enables easy scaling

## Security Considerations

This is a demonstration project. For production:
- Add Spring Security
- Implement OAuth2/JWT authentication
- Enable HTTPS/TLS
- Add rate limiting
- Implement circuit breakers
