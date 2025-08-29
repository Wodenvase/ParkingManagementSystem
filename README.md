# Parking System (Lite) - 3 services

Services:
- gateway-service (Spring Cloud Gateway)
- user-service (Auth/JWT)
- parking-service (Parking slots/booking)

Includes Dockerfiles, K8s manifests, Helm skeleton, CI, and Makefile.

## Quick start
- Java 17 + Maven
- Build: mvn -B package -DskipTests
- Run service: mvn spring-boot:run -Dspring-boot.run.profiles=local
