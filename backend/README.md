# Backend (Spring Boot)

Prerequisites: Java 17, Maven, MySQL

Run locally:

```bash
# set database credentials in backend/src/main/resources/application.properties
mvn -f backend/pom.xml spring-boot:run
```

Build jar:

```bash
mvn -f backend/pom.xml clean package
java -jar backend/target/ecommerce-backend-0.0.1-SNAPSHOT.jar
```

Import sample products (after backend is running):

```bash
./backend/scripts/import-sample.sh http://localhost:8080
```

Dev admin credentials (JWT)

- A dev admin user is seeded on startup if missing: username: `admin`, password: `adminpass`.
- To log in, POST to `/api/auth/login` with JSON `{ "username": "admin", "password": "adminpass" }` and you'll receive `{ "token": "..." }`.
- Send `Authorization: Bearer <token>` on admin requests (import, create, update, delete).

The frontend admin UI now authenticates via `/api/auth/login` and stores the token in `localStorage`.

Supplier import prototype

- Endpoint: `POST /api/suppliers/import-url` with JSON `{ "url": "<supplier product url>" }`.
- The prototype fetches the URL and maps Open Graph/meta tags (title, description, image, product:price:amount) into a `Product` and saves it.
- This is a heuristic prototype and may not work for all supplier pages; for robust integrations we'll implement supplier-specific adapters or use official supplier APIs.
