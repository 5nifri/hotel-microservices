# Hotel Microservices

## Architecture
- **Eureka Server** (port 8761) : Service Discovery
- **Config Server** (port 8888) : Configuration centralisée
- **API Gateway** (port 8085) : Point d'entrée unique
- **Chambre Service** (port 8081) : Spring Boot + MySQL
- **Reservation Service** (port 8082) : Node.js + MongoDB
- **Keycloak** (port 8087) : Sécurité + JWT

## Communication
- **Synchrone** : Feign Client (Chambre → Reservation)
- **Asynchrone** : RabbitMQ

## Lancement
```bash
docker-compose up --build
```

## Technologies
- Spring Boot 4.0.7
- Node.js 18
- Angular 17
- MySQL 8
- MongoDB 7
- RabbitMQ
- Keycloak 26
- Docker
