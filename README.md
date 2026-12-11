# Vehicle Management System

A Spring Boot web application to manage vehicle records: add, view, update, delete and search.

**Tech stack:** Java 17 · Spring Boot 3.3 · Spring MVC · Thymeleaf · Spring Data JPA (Hibernate) · MySQL · Bean Validation

## Features

| Feature | URL |
|---|---|
| Home | `GET /` |
| Add Vehicle (ID, Model, Brand, Year, OwnerName) | `GET /add`, `POST /save` |
| View Vehicles | `GET /view` |
| Update Vehicle | `GET /edit/{id}`, `POST /update/{id}` |
| Delete Vehicle | `POST /delete/{id}` (with confirmation) |
| Search by brand and/or year | `GET /view?brand=honda&year=2021` |

Form input is validated on the server (required fields, length limits, year between 1886 and 2100), and success / error messages are shown after each action.

## Project structure

```
src/main/java/com/vehicle
├── VehicleApplication.java
├── controller   AddVehicleController, ViewVehicleController,
│                UpdateVehicleController, DeleteVehicleController, HomeController
├── model        Vehicle.java (JPA entity)
├── repository   VehicleRepository.java
├── service      VehicleService.java, VehicleServiceImpl.java
└── util         DataInitializer.java (optional demo data)
src/main/resources
├── templates    index, add_vehicle, view_vehicles, update_vehicle (.html)
├── static/css   style.css
└── application.properties
database/schema.sql   (optional; Hibernate creates the table automatically)
```

## Database schema (`vehicle` table)

| Column | Type | Constraints |
|---|---|---|
| id | INT | PRIMARY KEY, AUTO_INCREMENT |
| model | VARCHAR(100) | NOT NULL |
| brand | VARCHAR(50) | NOT NULL |
| year | INT | NOT NULL |
| ownername | VARCHAR(100) | NOT NULL |

## How to run

**Requirements:** JDK 17+, Maven 3.9+ (or an IDE such as Eclipse/STS/IntelliJ), MySQL 8 running on port 3306.

1. Set your MySQL credentials, either by editing `src/main/resources/application.properties`
   or with environment variables:
   ```bash
   # Linux / macOS
   export DB_USERNAME=root
   export DB_PASSWORD=your_password
   # Windows (PowerShell)
   $env:DB_USERNAME="root"; $env:DB_PASSWORD="your_password"
   ```
   The `vehicle_db` database is created automatically if it doesn't exist.
2. Start the app:
   ```bash
   mvn spring-boot:run
   ```
3. Open <http://localhost:8081>

Optional: set `app.seed-demo-data=true` in `application.properties` to insert three sample vehicles when the table is empty.

## Tests

```bash
mvn test
```

The unit tests cover the service layer (search, update, delete) with a mocked repository, so they don't need MySQL.
