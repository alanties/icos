# Inventory Control & Ordering System

This application is designed to manage inventory, products, orders, and users. Its main goal is not only to track entities (warehouses, items, orders) but also to provide integration with XML documentation (e.g., for data import/export) and to enable chat notifications and logging to keep users informed about system activities in real time.

In this way, the application will not just be a data management tool, but part of a broader document workflow and notification system.
## Project Goals

The main purpose of this project is to practice building a structured backend using Java and Spring Boot.  
The system includes basic features like:

- Managing warehouses, items, orders, and users
- Creating, updating, and deleting entities via REST and GraphQL APIs
- Using PostgreSQL for data storage

Planned features include:

- Reading and exporting data in XML format
- Sending notifications to a chat system
- Logging changes and user actions for traceability

## Technologies

- Java 17
- Spring Boot 3
- Spring Data JPA
- Spring GraphQL
- MapStruct
- PostgreSQL
- Docker / Docker Compose

## How to Run

1. Make sure Docker and Docker Compose are installed.
2. Clone the repository.
3. Start the application:

```bash
docker-compose up --build
```

4. Access the application:
    - REST API: `http://localhost:8080/api`
    - GraphQL Playground: `http://localhost:8080/graphiql`

## Structure

- `controller/` - REST endpoints
- `graphql/` - GraphQL resolvers
- `dto/` - Data transfer objects
- `mapper/` - MapStruct mappers
- `model/` - JPA entities
- `repository/` - Spring Data JPA repositories
- `service/` - Business logic
