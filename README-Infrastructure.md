# RevHub Microservices - Infrastructure Enhancements

## Monitoring Stack

### Prometheus (Port 9090)
- **Metrics Collection**: Scrapes metrics from all microservices
- **Service Discovery**: Auto-discovers services via Consul
- **Alerting Rules**: Configured for service health, response times, error rates

### Grafana (Port 3000)
- **Dashboards**: Pre-configured microservices dashboard
- **Visualization**: Service health, request rates, response times
- **Alerts**: Integration with Prometheus alerts
- **Credentials**: admin/admin

### Elasticsearch + Kibana (Ports 9200, 5601)
- **Centralized Logging**: Structured JSON logs from all services
- **Log Aggregation**: Logstash format for consistent parsing
- **Search & Analytics**: Full-text search across all service logs

## Security Enhancements

### OAuth2 JWT Integration
- **Shared Security Config**: Centralized authentication/authorization
- **JWT Token Validation**: Resource server configuration
- **CORS Configuration**: Cross-origin request handling

### Rate Limiting
- **Redis-based**: Distributed rate limiting via API Gateway
- **Per-service Limits**: Different limits for different service types
- **Burst Capacity**: Handles traffic spikes

### Circuit Breaker Pattern
- **Resilience4j**: Fault tolerance and resilience
- **Automatic Recovery**: Half-open state transitions
- **Timeout Protection**: Prevents cascading failures

## Deployment Commands

```bash
# Start monitoring stack
scripts\deploy-monitoring.bat

# Start all services with monitoring
docker-compose up -d

# View logs
docker-compose logs -f [service-name]
```

## Monitoring URLs
- **Prometheus**: http://localhost:9090
- **Grafana**: http://localhost:3000
- **Kibana**: http://localhost:5601
- **Consul**: http://localhost:8500

## Metrics Available
- HTTP request rates and response times
- JVM metrics (memory, GC, threads)
- Database connection pools
- Kafka consumer/producer metrics
- Custom business metrics