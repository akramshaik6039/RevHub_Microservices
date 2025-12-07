#!/bin/bash

# Build all services
echo "Building all microservices..."

# Build User Service
echo "Building User Service..."
cd backend-services/user-service
mvn clean package -DskipTests
cd ../..

# Build Post Service
echo "Building Post Service..."
cd backend-services/post-service
mvn clean package -DskipTests
cd ../..

# Build Social Service
echo "Building Social Service..."
cd backend-services/social-service
mvn clean package -DskipTests
cd ../..

# Build Chat Service
echo "Building Chat Service..."
cd backend-services/chat-service
mvn clean package -DskipTests
cd ../..

# Build Notification Service
echo "Building Notification Service..."
cd backend-services/notification-service
mvn clean package -DskipTests
cd ../..

# Build Feed Service
echo "Building Feed Service..."
cd backend-services/feed-service
mvn clean package -DskipTests
cd ../..

# Build File Service
echo "Building File Service..."
cd backend-services/file-service
mvn clean package -DskipTests
cd ../..

# Build API Gateway
echo "Building API Gateway..."
cd backend-services/api-gateway
mvn clean package -DskipTests
cd ../..

echo "All services built successfully!"