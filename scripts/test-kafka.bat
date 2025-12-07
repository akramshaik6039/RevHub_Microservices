@echo off

echo Testing Kafka Integration...

echo.
echo ========================================
echo Starting Kafka Infrastructure
echo ========================================

docker-compose up -d zookeeper kafka

echo Waiting for Kafka to be ready...
timeout /t 30

echo.
echo ========================================
echo Testing Kafka Topics
echo ========================================

echo Creating test topics...
docker exec revhub-kafka kafka-topics --create --topic user-events --bootstrap-server localhost:9092 --partitions 3 --replication-factor 1
docker exec revhub-kafka kafka-topics --create --topic post-events --bootstrap-server localhost:9092 --partitions 3 --replication-factor 1
docker exec revhub-kafka kafka-topics --create --topic social-events --bootstrap-server localhost:9092 --partitions 3 --replication-factor 1
docker exec revhub-kafka kafka-topics --create --topic chat-events --bootstrap-server localhost:9092 --partitions 3 --replication-factor 1

echo.
echo Listing topics...
docker exec revhub-kafka kafka-topics --list --bootstrap-server localhost:9092

echo.
echo ========================================
echo Testing Message Production/Consumption
echo ========================================

echo Sending test message to user-events topic...
echo {"eventType":"USER_REGISTERED","userId":1,"username":"testuser","email":"test@example.com","timestamp":1234567890} | docker exec -i revhub-kafka kafka-console-producer --topic user-events --bootstrap-server localhost:9092

echo.
echo Reading messages from user-events topic (will timeout after 10 seconds)...
timeout /t 10 docker exec revhub-kafka kafka-console-consumer --topic user-events --from-beginning --bootstrap-server localhost:9092

echo.
echo ========================================
echo Kafka Test Complete!
echo ========================================
echo.
echo Topics created:
echo - user-events
echo - post-events  
echo - social-events
echo - chat-events
echo.
echo Start services to see event processing:
echo   docker-compose up -d