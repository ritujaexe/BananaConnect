# BananaConnect (BanaKart) — MCA Review Prototype

A review/demo prototype for banana-plant ordering and delivery coordination. It uses Java 17, Spring Boot 4.1.3, Spring Data JPA, Spring Security sessions + BCrypt, MySQL 8, Bootstrap 5, vanilla JavaScript, Leaflet/OpenStreetMap and Chart.js.

## Demo accounts
All demo passwords are `Demo@123`.

| Login as | Email | Password |
|---|---|---|
| Farmer | farmer@demo.com | Demo@123 |
| Dealer | dealer@demo.com | Demo@123 |
| Driver | driver@demo.com | Demo@123 |

Select the matching role on the login screen. A mismatched role is rejected. Farmer and Driver can register; Dealer is seeded.

## Run in VS Code

1. Install JDK 17, Maven 3.9+, MySQL 8 and the Java Extension Pack for VS Code.
2. Start MySQL and create the database:

   ```sql
   CREATE DATABASE banakart;
   ```

3. Open `src/main/resources/application.properties` and set `spring.datasource.username` and `spring.datasource.password` to your MySQL credentials.
4. Open the project root (the folder containing `pom.xml`) in VS Code.
5. In the terminal run:

   ```bash
   mvn clean spring-boot:run
   ```

6. Visit http://localhost:8080. Hibernate creates/updates the tables. The `CommandLineRunner` inserts demo data the first time the database is empty.

To reset demo data, drop and recreate the database, then restart the application.

## Project layout

```text
BanaKart/
├── pom.xml
├── README.md
├── uploads/                         # damage photos saved here
└── src/main/
    ├── java/com/BanaKart/BanaKart/
    │   ├── BanaKartApplication.java
    │   ├── config/SecurityConfig.java
    │   ├── model/Domain.java
    │   ├── repo/                      # Spring Data repositories
    │   ├── service/SeedData.java
    │   └── web/                      # authentication + REST APIs
    └── resources/
        ├── application.properties
        └── static/                    # HTML, CSS, JS, sample CSV
```

## Main demo flow

- Farmer logs in, views seeded orders, and places an order. The app calculates a sample amount using a simple per-plant rate.
- Dealer views orders, records an external company request and bill, assigns a driver and truck, reviews complaints, records payments and views income/cost/profit summaries.
- Driver views assigned deliveries, starts a delivery, shares browser GPS while the page remains open, adds an expense and marks the delivery completed.
- Farmer/dealer can view the latest recorded delivery location on a Leaflet map. The map refreshes every 10 seconds when tracking is selected.
- Dealer can import farmer rows from CSV and download an order CSV report.

## CSV sample

Use `src/main/resources/static/sample-farmers.csv`. Columns: `name,village,phone,address`. The first header row is optional. Keep values comma-free for this simple CSV importer.

## Limitations (important for review)

- GPS sharing runs only while the driver's dashboard is open; there is no background tracking. Real-phone geolocation requires permission and HTTPS (localhost is generally treated as a secure development origin).
- Weak connectivity leaves the last saved location visible with its last-updated timestamp.
- The plant company is external and is not a login/user in the application. Dealer records requests and bills manually.
- No online payment gateway; payments are entered manually. No SMS/WhatsApp notifications and no ETA prediction.
- English only. Damage-photo upload is limited to 2 MB and saved to the local `uploads/` folder.
- Demo data and pricing are illustrative. Profit is calculated as recorded farmer payments minus recorded company bills minus recorded transport expenses; farmer collections are not treated as profit by themselves. Replacement/cost rules must be finalised with the dealer.
- This is a web application, not an Android app. It is a single-dealer review prototype, not a multi-tenant production service.
- The prototype keeps the domain model deliberately simple for a college review. It is not production-hardened: add stronger ownership checks, database foreign-key mappings, audit logging, secure deployment configuration and comprehensive automated tests before real business use.

## Dependencies

Existing dependencies retained: Spring Web MVC, Spring Data JPA, Spring Validation and MySQL Connector/J. Spring Security is included for session-based authentication/authorization and BCrypt password hashing. Thymeleaf starter is present but the UI is served as static HTML; it can be removed without changing the static frontend.
