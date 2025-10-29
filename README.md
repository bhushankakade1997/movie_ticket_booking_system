# Movie Ticket Booking System

A Spring Boot 3 (Java 17) project for Movie Ticket Booking.

## How to Run
1. Navigate to project root (`D:\W\movie-booking`).
2. Run: `mvn spring-boot:run`
3. Access H2 console: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

## Sample Flow (via Postman)
1. **Register User**
   POST http://localhost:8080/api/auth/register  
   Body: {"username":"user1","password":"pass"}

2. **Login**
   POST http://localhost:8080/api/auth/login  
   Body: {"username":"user1","password":"pass"}

3. **Book Seats**
   POST http://localhost:8080/api/book  
   Header: X-USER: <userId>  
   Body: {"showId":1,"seatNumbers":["A1","A2"],"promo":"FREE1"}

Admin endpoints are available under `/api/admin` for movies, shows, and seats.

# Project Structure
```
D:\W\movie-booking
│
├── pom.xml                      → Maven config (Java 17, Spring Boot)
├── src/
│   ├── main/java/com/w/moviebooking/
│   │   ├── Application.java
│   │   ├── controller/      → REST endpoints
│   │   ├── service/         → Business logic
│   │   ├── repo/            → Spring Data JPA interfaces
│   │   ├── model/           → Entities: Movie, Show, Booking, User, Promo
│   │   └── config/          → Basic security / role setup
│   └── resources/
│       ├── application.properties
│       └── data.sql         → Demo data for testing
├── postman_collection.json  → All ready API tests
└── README.md                → (you can replace with the one I gave)
```