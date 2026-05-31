# e-commerce-app

Monorepo skeleton with a React frontend and Java (Spring Boot) backend.

Quick start

Database:

# configure the MySQL database for the backend application
MySQL:
sudo service mysql status
sudo service mysql start
sudo mysql -e "CREATE DATABASE IF NOT EXISTS ecommerce; CREATE USER IF NOT EXISTS 'ecomuser'@'localhost' IDENTIFIED BY 'StrongPassword123!'; GRANT ALL PRIVILEGES ON ecommerce.* TO 'ecomuser'@'localhost'; FLUSH PRIVILEGES;"

Backend:

```bash
# configure MySQL in backend/src/main/resources/application.properties
mvn -f backend/pom.xml spring-boot:run
```

Frontend:

```bash
cd frontend
npm install
npm run dev
```
