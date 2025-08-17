# Order Management System – Spring Boot Backend

Features:
- JWT auth (login, register), stateless security
- CRUD: Customer, Product, Order (+items), Invoice
- Business rules: stock validation, total calculation, auto-invoice on COMPLETED
- Paging/sorting/filtering for products
- Inquiry APIs: orders by customer, invoice by order
- Swagger UI at `/swagger-ui.html`
- Profiles: `dev` (H2, ready to run) and `pg` (PostgreSQL)

## Run (dev, H2)
```bash
./mvnw spring-boot:run
# or: mvn spring-boot:run
```
Login with seeded user: `admin` / `admin123`.

## Switch to PostgreSQL
Create DB and set env or edit `application-pg.yml`:
```
spring.datasource.url=jdbc:postgresql://localhost:5432/oms
spring.datasource.username=postgres
spring.datasource.password=postgres
```
Run with profile:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=pg
```
