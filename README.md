# Shopper | Retail Operations API

**More Clarity at :** https://siddhubn.github.io/Shopper-Retail-Management-and-Operations-Platform/

A Spring Boot prototype for creating, listing, updating, and deleting mall administrator records. It uses Java 17, Spring Web, Spring Data JPA, and PostgreSQL. The controller handles HTTP requests, the service handles record operations, and the repository persists them.

## Run locally

Install JDK 17 and PostgreSQL. Create a disposable database and a local role, then set:

- `SPRING_DATASOURCE_URL`: for example, `jdbc:postgresql://localhost:5432/shopper`
- `SPRING_DATASOURCE_USERNAME`: your local database role
- `SPRING_DATASOURCE_PASSWORD`: that role’s local password

Run `sh mvnw spring-boot:run` from the root (Windows: `mvnw.cmd spring-boot:run`). The development API listens on port 8080 and updates its database schema at startup.

| Method | Route | Purpose |
| --- | --- | --- |
| GET | `/getadmin` | List records |
| POST | `/addadmin` | Create a record |
| PUT | `/updateadmin` | Update a record by ID |
| DELETE | `/deleteadmin/{aid}` | Delete a record by ID |

This is a local learning project, not an authenticated admin console. Use fictional records only and keep the service off public networks.
