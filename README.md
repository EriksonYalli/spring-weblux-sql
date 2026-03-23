# Spring WebFlux Product CRUD

This is a reactive Spring Boot application that provides CRUD operations for products using WebFlux and PostgreSQL (Neon).

## Features

- Reactive CRUD operations for Product entity
- PostgreSQL database with R2DBC
- OpenAPI/Swagger documentation
- Lombok for reducing boilerplate code

## Product Entity

The Product entity has the following fields:
- id (UUID)
- name (String)
- description (String)
- price (BigDecimal)
- category (String)
- stock (Integer)
- createdAt (LocalDateTime)
- updatedAt (LocalDateTime)

## API Endpoints

- GET /api/products - Get all products
- GET /api/products/{id} - Get product by ID
- POST /api/products - Create a new product
- PUT /api/products/{id} - Update a product
- DELETE /api/products/{id} - Delete a product
- GET /api/products/category/{category} - Get products by category

## Setup

1. Create a PostgreSQL database in Neon named `nombre_apellido_00` (replace with your actual name).
2. Update the database URL in `application.properties` if necessary.
3. Run the application with `mvn spring-boot:run`.

## Testing

Use Postman or access the Swagger UI at `http://localhost:8080/webjars/swagger-ui/index.html` for testing the API.

## Build

```bash
mvn clean compile
mvn spring-boot:run
```