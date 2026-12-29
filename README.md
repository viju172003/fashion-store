# Fashion Store (Spring Boot)

Register, log in, browse and search products, manage a cart and place orders.

## Run
Needs Java 17+ and Maven.

    mvn spring-boot:run

Open http://localhost:8080

Uses an H2 file database by default. For MySQL, set `DB_PASSWORD` and run:

    mvn spring-boot:run -Dspring-boot.run.profiles=mysql

## API
- `POST /api/auth/register`
- `GET /api/products` (public), `POST`, `DELETE /{id}` (logged in)
- `GET /api/cart`, `POST`/`DELETE /api/cart/{productId}`
- `GET`/`POST /api/orders`

## Limitation
Demo project: any logged-in user can add or delete products, and there is no HTTPS.
