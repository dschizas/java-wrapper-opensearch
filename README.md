# OpenSearch Spring Boot Integration

A simple Spring Boot application demonstrating integration with OpenSearch running locally via Docker.

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Docker and Docker Compose

## Project Structure

```
.
├── app/                    # Spring Boot application
│   ├── src/
│   └── pom.xml
├── opensearch/             # OpenSearch Docker setup
│   └── docker-compose.yml
└── README.md
```

## Getting Started

### 1. Start OpenSearch

Navigate to the `opensearch` directory and start OpenSearch using Docker Compose:

```bash
cd opensearch
docker-compose up -d
```

Wait for OpenSearch to be fully up and running (usually takes 30-60 seconds). You can verify it's ready by checking:

```bash
curl http://localhost:9200
```

You should see a JSON response with cluster information.

### 2. Build and Run the Spring Boot Application

Navigate to the `app` directory:

```bash
cd ../app
mvn clean install
mvn spring-boot:run
```

The application will start on port 8080.

## Testing the Integration

### Check Application Health

Test if the application is running:

```bash
curl http://localhost:8080/api/ping
```

Expected response:
```json
{
  "message": "Application is running"
}
```

### Check OpenSearch Connection

Test the connection to OpenSearch:

```bash
curl http://localhost:8080/api/health
```

Expected response:
```json
{
  "status": "UP",
  "opensearch": {
    "cluster_name": "docker-cluster",
    "status": "GREEN",
    "number_of_nodes": 1,
    "number_of_data_nodes": 1
  }
}
```

### Access OpenSearch Dashboards (Optional)

OpenSearch Dashboards UI is available at:
- URL: http://localhost:5601

## Stopping the Services

### Stop Spring Boot Application
Press `Ctrl+C` in the terminal where the application is running.

### Stop OpenSearch
```bash
cd opensearch
docker-compose down
```

To remove volumes as well:
```bash
docker-compose down -v
```

## Configuration

### OpenSearch Connection Settings

Edit `app/src/main/resources/application.yml` to configure the OpenSearch connection:

```yaml
opensearch:
  host: localhost
  port: 9200
  scheme: http
```

## Next Steps

- Add document indexing capabilities
- Implement search functionality
- Add data models and repositories
- Configure security (currently disabled for local development)
- Add integration tests

## Troubleshooting

**Issue**: Cannot connect to OpenSearch
- Verify OpenSearch is running: `docker ps`
- Check OpenSearch logs: `docker logs opensearch`
- Ensure port 9200 is not in use by another service

**Issue**: Maven build fails
- Verify Java 17+ is installed: `java -version`
- Clean Maven cache: `mvn clean`

