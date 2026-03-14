# GoodWatch — Movie Rating Platform

![Java](https://img.shields.io/badge/Java-11-orange?logo=java) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.x-brightgreen?logo=springboot) ![MongoDB](https://img.shields.io/badge/Database-MongoDB-green?logo=mongodb) ![JWT](https://img.shields.io/badge/Auth-JWT-orange) ![Maven](https://img.shields.io/badge/Build-Maven-blue?logo=apachemaven)

A **movie review and rating platform** REST API — think IMDb or Letterboxd — built with Spring Boot, MongoDB, and JWT-based authentication. Users can register, log in, browse movies, and submit ratings with comments.

---

## Features

- **JWT Authentication** — Stateless login with `JwtUtil` and `JwtRequestFilter`
- **Movie Catalog** — Browse and search movies via REST API
- **Ratings & Reviews** — Users submit star ratings with text comments
- **User Management** — Registration and authentication flow
- **MongoDB Storage** — Flexible document model for movies, users, and ratings
- **Spring Security Integration** — Secured endpoints with role-based access

---

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 11 | Core language |
| Spring Boot 2.x | Application framework |
| Spring Data MongoDB | Document persistence |
| Spring Security | Authentication & authorization |
| JWT (JJWT) | Stateless token-based auth |
| Lombok | Boilerplate reduction |
| Maven | Build & dependency management |

---

## Data Model

```
User
├── userId, username, email, password (hashed)
└── roles

Movie
├── movieId, title, genre, releaseYear
└── averageRating

UserRatings
├── userId → User
├── movieId → Movie
├── rating (1–5 stars)
└── comment (RatingComment)
```

---

## Project Structure

```
src/main/java/com/example/goodWatch/
├── GoodWatchApplication.java
├── controller/
│   ├── AuthenticationController.java    # POST /login, POST /register
│   ├── MovieController.java             # GET /movies, GET /movies/{id}
│   ├── RatingController.java            # POST /ratings, GET /ratings/{movieId}
│   └── UserController.java             # User management
├── service/
│   ├── MovieService.java
│   ├── RatingService.java
│   ├── UserService.java
│   └── MyUserDetailsService.java       # Spring Security UserDetailsService
├── dao/
│   ├── MovieDAO.java
│   ├── UserDAO.java
│   └── RatingDAO.java
├── model/
│   ├── Movie.java, User.java
│   ├── UserRatings.java, RatingComment.java
│   └── AuthenticationRequest/Response.java
└── security/
    ├── JwtUtil.java                     # JWT generation & validation
    ├── JwtRequestFilter.java            # Filter — validates token per request
    └── SecurityConfigurer.java          # Spring Security config
```

---

## API Endpoints

| Method | Endpoint | Auth | Description |
|--------|----------|------|-------------|
| POST | `/authenticate` | Public | Login — returns JWT token |
| GET | `/movies` | JWT required | List all movies |
| GET | `/movies/{id}` | JWT required | Get movie details |
| POST | `/ratings` | JWT required | Submit a rating |
| GET | `/ratings/{movieId}` | JWT required | Get ratings for a movie |

---

## How to Run

### Prerequisites
- Java 11+
- Maven 3.6+
- MongoDB (local port 27017 or Atlas URI)

### Configuration (`application.properties`)
```properties
spring.data.mongodb.uri=mongodb://localhost:27017/goodwatchdb
jwt.secret=your-secret-key
```

### Steps
```bash
git clone <repo-url>
cd goodWatch
mvn spring-boot:run
```

### Sample Login Request
```bash
curl -X POST http://localhost:8080/authenticate \
  -H "Content-Type: application/json" \
  -d '{"username": "john", "password": "secret"}'
```

Use the returned JWT token in subsequent requests:
```
Authorization: Bearer <token>
```
