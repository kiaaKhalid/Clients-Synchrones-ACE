# API Documentation

## Discovery Service

### Eureka Dashboard
```
GET http://localhost:8761
```
Access the Eureka web dashboard to view registered services.

### Service Registry
```
GET http://localhost:8761/eureka/apps
```
Returns XML representation of all registered applications.

## Vehicle Service

### Get Vehicle by Client ID

**Endpoint:** `GET /api/vehicles/byClient/{clientId}`

**Description:** Retrieves vehicle information for a specific client.

**Parameters:**
- `clientId` (path parameter): The unique identifier of the client

**Response:**
```json
{
  "vehicleId": 10,
  "brand": "Toyota",
  "model": "Yaris",
  "clientId": 1
}
```

**Example:**
```bash
curl http://localhost:8081/api/vehicles/byClient/1
```

## Client Service

### RestTemplate Endpoint

**Endpoint:** `GET /api/clients/{clientId}/vehicle/rest`

**Description:** Retrieves vehicle using RestTemplate HTTP client.

**Example:**
```bash
curl http://localhost:8080/api/clients/1/vehicle/rest
```

### Feign Endpoint

**Endpoint:** `GET /api/clients/{clientId}/vehicle/feign`

**Description:** Retrieves vehicle using Feign declarative client.

**Example:**
```bash
curl http://localhost:8080/api/clients/1/vehicle/feign
```

### WebClient Endpoint

**Endpoint:** `GET /api/clients/{clientId}/vehicle/webclient`

**Description:** Retrieves vehicle using WebClient reactive client.

**Example:**
```bash
curl http://localhost:8080/api/clients/1/vehicle/webclient
```

## Health Checks

All services expose health check endpoints:

```bash
# Discovery Service
curl http://localhost:8761/actuator/health

# Vehicle Service
curl http://localhost:8081/actuator/health

# Client Service
curl http://localhost:8080/actuator/health
```

## Error Responses

### 404 Not Found
```json
{
  "timestamp": "2025-12-23T15:00:00.000+00:00",
  "status": 404,
  "error": "Not Found",
  "path": "/api/vehicles/byClient/999"
}
```

### 500 Internal Server Error
```json
{
  "timestamp": "2025-12-23T15:00:00.000+00:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "Service temporarily unavailable"
}
```

## Rate Limiting

Currently no rate limiting is implemented. For production:
- Implement API Gateway with rate limiting
- Use Spring Cloud Gateway or Netflix Zuul
- Configure appropriate limits per endpoint
