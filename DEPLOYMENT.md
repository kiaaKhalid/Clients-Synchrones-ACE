# Deployment Guide

## Local Deployment

### Prerequisites
- JDK 17
- Maven 3.6+
- Git

### Steps

1. Clone repository
```bash
git clone https://github.com/kiaaKhalid/Clients-Synchrones-ACE.git
cd Clients-Synchrones-ACE
```

2. Build all services
```bash
./build-all.sh
```

3. Run services
```bash
./run-all.sh
```

## Docker Deployment

### Build Docker images

```bash
# Build all services
docker-compose build
```

### Run with Docker Compose

```bash
docker-compose up -d
```

### Verify deployment

```bash
# Check running containers
docker-compose ps

# View logs
docker-compose logs -f
```

## Cloud Deployment

### AWS ECS

1. Create ECR repositories
2. Push Docker images
3. Create ECS task definitions
4. Deploy to ECS cluster

### Google Cloud Run

```bash
# Build and push
gcloud builds submit --tag gcr.io/PROJECT_ID/discovery-service

# Deploy
gcloud run deploy discovery-service \
  --image gcr.io/PROJECT_ID/discovery-service \
  --platform managed
```

### Azure Container Instances

```bash
# Create resource group
az group create --name microservices-rg --location eastus

# Deploy container
az container create \
  --resource-group microservices-rg \
  --name discovery-service \
  --image your-registry/discovery-service \
  --ports 8761
```

## Kubernetes Deployment

### Create deployments

```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: discovery-service
spec:
  replicas: 1
  selector:
    matchLabels:
      app: discovery-service
  template:
    metadata:
      labels:
        app: discovery-service
    spec:
      containers:
      - name: discovery-service
        image: discovery-service:1.0.0
        ports:
        - containerPort: 8761
```

### Apply configurations

```bash
kubectl apply -f k8s/
```

## Monitoring Setup

### Prometheus

```yaml
scrape_configs:
  - job_name: 'spring-boot'
    metrics_path: '/actuator/prometheus'
    static_configs:
      - targets: ['localhost:8080', 'localhost:8081']
```

### Grafana Dashboards

- Import Spring Boot dashboard (ID: 11378)
- Configure Prometheus data source
- Set up alerts for critical metrics
