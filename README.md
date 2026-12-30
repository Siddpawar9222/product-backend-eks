# Product Service (Spring Boot + Thymeleaf)

Minimal database-free Spring Boot app with a single Thymeleaf page for learning Kubernetes.

## Run locally (port 8080)
```bash
mvn spring-boot:run
```

Open http://localhost:8080

## Endpoints
| Method | URL                | Purpose                                  |
|--------|--------------------|------------------------------------------|
| GET    | `/`                | Single Thymeleaf page (shows pod/host)   |
| GET    | `/actuator/health` | Health check for Kubernetes probes       |
