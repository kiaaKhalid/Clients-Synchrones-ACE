#!/bin/bash
echo "Starting all services..."
cd discovery-service && mvn spring-boot:run &
sleep 15
cd vehicle-service && mvn spring-boot:run &
sleep 10
cd client-service && mvn spring-boot:run &
echo "✅ All services started!"
