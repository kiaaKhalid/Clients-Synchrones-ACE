# Synchronous HTTP Clients Comparison: RestTemplate vs Feign vs WebClient

A comprehensive microservices case study demonstrating and comparing three different approaches for synchronous HTTP communication in Spring Boot applications, with support for both Eureka and Consul service discovery.

## 📋 Table of Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Running the Services](#running-the-services)
- [Testing the HTTP Clients](#testing-the-http-clients)
- [Performance Testing](#performance-testing)
- [Service Discovery Comparison](#service-discovery-comparison)
- [Author](#author)

## 🎯 Overview

This project demonstrates three different HTTP client approaches for inter-service communication in a microservices architecture:

1. **RestTemplate** - Traditional Spring REST client (blocking, synchronous)
2. **Feign** - Declarative REST client with minimal boilerplate
3. **WebClient** - Modern reactive client (used synchronously in this project)

The project includes performance testing capabilities using JMeter to compare latency, throughput, CPU usage, and memory consumption across all three approaches.

## 🏗️ Architecture

The system consists of three microservices:

```
┌─────────────────────┐
│  Discovery Service  │  (Eureka Server)
│    Port: 8761       │
└─────────────────────┘
          │
          │ Service Registration
          │
    ┌─────┴─────┐
    │           │
┌───▼────┐  ┌──▼──────┐
│ Client │  │ Vehicle │
│Service │◄─┤ Service │
│Port:   │  │ Port:   │
│8080    │  │ 8081    │
└────────┘  └─────────┘
```

### Services

- **Discovery Service**: Netflix Eureka server for service registration and discovery
- **Vehicle Service**: Provides vehicle information via REST API
- **Client Service**: Demonstrates three different HTTP clients to communicate with Vehicle Service

## 🛠️ Technologies Used

- **Java 17**
- **Spring Boot 3.2.3**
- **Spring Cloud 2023.0.0**
- **Netflix Eureka** - Service Discovery
- **Consul** - Alternative Service Discovery (profile-based)
- **OpenFeign** - Declarative REST Client
- **WebFlux** - Reactive Web Framework (for WebClient)
- **Lombok** - Reduce Boilerplate Code
- **Maven** - Build Tool
- **JMeter** - Performance Testing

## 📁 Project Structure

```
.
├── discovery-service/          # Eureka Server
│   ├── src/main/java/com/kiaa/discovery/
│   │   └── DiscoveryServiceApplication.java
│   └── src/main/resources/
│       └── application.yml
│
├── vehicle-service/            # Vehicle Information Provider
│   ├── src/main/java/com/kiaa/vehicle/
│   │   ├── VehicleServiceApplication.java
│   │   ├── controller/
│   │   │   └── VehicleController.java
│   │   └── model/
│   │       └── Vehicle.java
│   └── src/main/resources/
│       └── application.yml
│
├── client-service/             # HTTP Clients Demo
│   ├── src/main/java/com/kiaa/client/
│   │   ├── ClientServiceApplication.java
│   │   ├── controller/
│   │   │   └── ClientController.java
│   │   ├── config/
│   │   │   └── HttpClientConfiguration.java
│   │   └── feign/
│   │       └── VehicleFeignClient.java
│   └── src/main/resources/
│       └── application.yml
│
├── test_plan.jmx               # JMeter Performance Test Plan
├── README.md                   # This file
└── RAPPORT.md                  # Detailed Performance Report
```

## ✅ Prerequisites

- **JDK 17** or higher
- **Maven 3.6+**
- **JMeter 5.x** (for performance testing)
- **Consul** (optional, for Consul profile)

## 🚀 Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/kiaaKhalid/Clients-Synchrones-ACE.git
cd Clients-Synchrones-ACE
```

### 2. Build All Services

```bash
# Build Discovery Service
cd discovery-service
mvn clean install
cd ..

# Build Vehicle Service
cd vehicle-service
mvn clean install
cd ..

# Build Client Service
cd client-service
mvn clean install
cd ..
```

## ▶️ Running the Services

### Using Eureka (Default Profile)

Start services in the following order:

```bash
# 1. Start Discovery Service (Eureka)
cd discovery-service
mvn spring-boot:run

# 2. Start Vehicle Service
cd vehicle-service
mvn spring-boot:run

# 3. Start Client Service
cd client-service
mvn spring-boot:run
```

### Using Consul (Alternative)

```bash
# 1. Start Consul
consul agent -dev

# 2. Start Vehicle Service with Consul profile
cd vehicle-service
mvn spring-boot:run -Dspring-boot.run.profiles=consul

# 3. Start Client Service with Consul profile
cd client-service
mvn spring-boot:run -Dspring-boot.run.profiles=consul
```

### Verify Services

- **Eureka Dashboard**: http://localhost:8761
- **Vehicle Service**: http://localhost:8081/api/vehicles/byClient/1
- **Client Service**: http://localhost:8080

## 🧪 Testing the HTTP Clients

The Client Service exposes three endpoints, each using a different HTTP client:

### 1. RestTemplate Endpoint

```bash
curl http://localhost:8080/api/clients/1/vehicle/rest
```

**Characteristics:**
- Traditional Spring HTTP client
- Blocking/synchronous
- Simple and straightforward
- In maintenance mode (not recommended for new projects)

### 2. Feign Endpoint

```bash
curl http://localhost:8080/api/clients/1/vehicle/feign
```

**Characteristics:**
- Declarative REST client
- Minimal boilerplate code
- Excellent for microservices
- Automatic load balancing

### 3. WebClient Endpoint

```bash
curl http://localhost:8080/api/clients/1/vehicle/webclient
```

**Characteristics:**
- Modern reactive client
- Can be used synchronously or asynchronously
- Better performance than RestTemplate
- Recommended for new applications

## 📊 Performance Testing

### Using JMeter

1. Open JMeter and load `test_plan.jmx`
2. Configure thread groups for different load levels:
   - 10 concurrent users
   - 50 concurrent users
   - 100 concurrent users
   - 200 concurrent users
   - 500 concurrent users

3. Run tests for each HTTP client endpoint:
   - `/api/clients/1/vehicle/rest`
   - `/api/clients/1/vehicle/feign`
   - `/api/clients/1/vehicle/webclient`

4. Collect metrics:
   - Average response time (ms)
   - Throughput (requests/second)
   - P95 latency
   - Error rate

### CPU and Memory Monitoring

Monitor resource usage during load tests:

```bash
# Using top
top -pid $(pgrep -f client-service)

# Using htop (if installed)
htop -p $(pgrep -f client-service)
```

For detailed performance results and analysis, see [RAPPORT.md](RAPPORT.md).

## 🔍 Service Discovery Comparison

### Eureka vs Consul

| Feature | Eureka | Consul |
|---------|--------|--------|
| **Type** | AP (Availability, Partition tolerance) | CP (Consistency, Partition tolerance) |
| **Health Checks** | Client-side heartbeats | Server-side health checks |
| **Configuration** | Simple Spring Cloud integration | Requires external Consul agent |
| **Dashboard** | Built-in web UI | Built-in web UI + CLI |
| **Multi-datacenter** | Limited | Native support |

## 👨‍💻 Author

**KiAA Khalid**
- Email: kiaa.khalid@example.com
- GitHub: [@kiaaKhalid](https://github.com/kiaaKhalid)
- Project: Synchronous HTTP Clients Case Study
- Version: 1.0.0
- Date: December 2025

## 📄 License

This project is created for educational purposes as part of a microservices architecture case study.

## 🙏 Acknowledgments

- Spring Cloud Team for excellent microservices tools
- Netflix OSS for Eureka
- HashiCorp for Consul
- Apache JMeter for performance testing capabilities

---

For detailed performance analysis, test results, and recommendations, please refer to [RAPPORT.md](RAPPORT.md).
