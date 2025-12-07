@echo off

echo Deploying monitoring and logging infrastructure...

echo Starting Prometheus...
docker-compose up -d prometheus

echo Starting Grafana...
docker-compose up -d grafana

echo Starting Elasticsearch...
docker-compose up -d elasticsearch

echo Starting Kibana...
docker-compose up -d kibana

echo Waiting for services to be ready...
timeout /t 30

echo Monitoring stack deployed successfully!
echo Prometheus: http://localhost:9090
echo Grafana: http://localhost:3000 (admin/admin)
echo Kibana: http://localhost:5601