# Product Catalog

Product Catalog is a Spring Boot web application for managing a product inventory. Users can create an account, sign in, view the catalog, and add products with a name, category, price, and quantity. Product and user data are stored in MySQL.

## Features

- Account registration, login, and logout
- Authenticated product inventory dashboard
- Add products with name, category, price, and quantity
- MySQL persistence through Spring Data JPA and Hibernate

## Technology stack

- Java 17+
- Spring Boot 4.2.1, Spring MVC, and Thymeleaf
- Spring Data JPA / Hibernate
- MySQL
- Maven Wrapper

## Requirements

- JDK 17 or newer
- MySQL Server

By default, the application connects to MySQL at `localhost:3306` and uses the `product_db` database. It can create that database automatically; the configured MySQL account must have permission to create and use it.

## Configuration

The database username and password are read from environment variables. Defaults are `root` and an empty password, respectively. Set values for your local MySQL installation before starting the application, and do not commit real credentials.

PowerShell:

```powershell
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "your-local-mysql-password"
```

Bash:

```bash
export DB_USERNAME=root
export DB_PASSWORD='your-local-mysql-password'
```

## Run locally

1. Start MySQL and configure the environment variables above.
2. From the project directory, run the Maven Wrapper:

   Windows:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   macOS/Linux:

   ```bash
   ./mvnw spring-boot:run
   ```

3. Visit [http://localhost:8090](http://localhost:8090), create an account, and sign in.

The default server port is `8090`. Spring Boot properties or environment variables can override the database connection and port.

## Build and test

Windows:

```powershell
.\mvnw.cmd test
.\mvnw.cmd package
```

macOS/Linux:

```bash
./mvnw test
./mvnw package
```

The integration test loads the Spring application context and therefore requires a reachable MySQL instance with compatible credentials.

## Project structure

```text
src/main/java/com/product/
  controller/   MVC request handlers
  main/         Spring Boot application entry point
  model/        JPA entities
  repository/   Spring Data repositories
  service/      Application services
src/main/resources/
  templates/    Thymeleaf views
  application.properties
src/test/       Automated tests
```

## Security note

This project is intended as a learning/demo application. Review authentication, password storage, validation, database permissions, and deployment configuration before using it with real users or production data.
