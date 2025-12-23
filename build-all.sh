#!/bin/bash
echo "Building all services..."
cd discovery-service && mvn clean package -DskipTests && cd ..
cd vehicle-service && mvn clean package -DskipTests && cd ..
cd client-service && mvn clean package -DskipTests && cd ..
echo "✅ All services built successfully!"
