# SkyBook – Flight Booking & Airline Management System

A console-based Java 17 project. It uses in-memory Java Collections and local file serialization; it does not use a database or external APIs.

## Run
1. Install JDK 17+ and Maven.
2. From this folder, run `mvn package`.
3. Run `java -cp target/classes com.skybook.MainApp`.

Or compile directly:
`javac -d out $(find src/main/java -name "*.java")`
`java -cp out com.skybook.MainApp`

## Demo
- Search seeded flights (Pune–Delhi, Mumbai–Bengaluru, Delhi–Mumbai).
- Register/login as a passenger.
- Book a seat and simulate UPI/card/cash payment.
- View bookings and cancel a booking.
- Save/load application data using Java object serialization in the `data/` folder.

Demo passenger: register a new account from the menu. Admin demo credentials are `admin@skybook.local` / `admin123`.

## Architecture
`ui` -> `service` -> `repository` -> in-memory collections; `storage` handles optional local serialization.
No database, Spring, ORM, Lombok, or external runtime dependencies.

## Notes
This is an educational simulation. Payments, airline schedules, fares, and cancellation rules are fictional. Do not enter real card or banking details.
