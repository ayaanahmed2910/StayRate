# StayRate

StayRate is a hotel rating application built with Spring Boot microservices. Users can rate hotels, and one request for a user returns that user together with their ratings and the hotels they rated.

## Services

| Service | Port | Database | What it does |
|---|---|---|---|
| ServiceRegistry | 8761 | none | Eureka server. The other services register here so they can find each other. |
| config-server | 8085 | none | Gives shared settings to user-service and Hotel-service, read from [micro-service-config](https://github.com/ayaanahmed2910/micro-service-config). |
| Api_Gateway | 8084 | none | The single entry point. It sends each request to the right service. |
| user-service | 8081 | PostgreSQL | Manages users, and collects their ratings and hotels from the other services. |
| Hotel-service | 8082 | MySQL | Manages hotels. |
| Rating-Service | 8083 | MongoDB | Manages ratings. |

```mermaid
flowchart LR
    Client --> Gateway[Api_Gateway :8084]
    Gateway --> User[user-service :8081]
    Gateway --> Hotel[Hotel-service :8082]
    Gateway --> Rating[Rating-Service :8083]
    User -->|OpenFeign| Rating
    User -->|OpenFeign + circuit breaker| Hotel
    User --> PostgreSQL[(PostgreSQL)]
    Hotel --> MySQL[(MySQL)]
    Rating --> MongoDB[(MongoDB)]
```

## Features

- Service discovery with Eureka
- One entry point with Spring Cloud Gateway
- Central settings with Spring Cloud Config
- Calls between services with OpenFeign
- Circuit breaker with Resilience4j: if Hotel-service is down, user-service still answers with a fallback hotel
- Input validation with clear error messages for users and hotels

## Tech stack

Java 21, Spring Boot 4.2.0, Spring Cloud 2026.0.0, Maven, Lombok, PostgreSQL, MySQL, MongoDB

## How to run

### 1. Prepare

- Install JDK 21 or newer, PostgreSQL, MySQL and MongoDB, and make sure the databases are running.
- Create the PostgreSQL database:

```sql
CREATE DATABASE stayrate_users;
```

The MySQL database `stayrate_hotels` and the MongoDB database `stayrate_ratings` are created automatically.

### 2. Set the database passwords

Passwords are not stored in the code. Set them as environment variables, for example in the IntelliJ run configuration of each service:

| Service | Variable | Database user |
|---|---|---|
| user-service | `POSTGRES_PASSWORD` | `postgres` |
| Hotel-service | `MYSQL_PASSWORD` | `root` |

### 3. Start the services in this order

1. ServiceRegistry
2. config-server
3. Hotel-service
4. Rating-Service
5. user-service
6. Api_Gateway

In IntelliJ, run each service's `...Application` class. Wait for "Started" before starting the next one. You can see the registered services at http://localhost:8761.

## API

Send all requests through the gateway at `http://localhost:8084`.

| Method | Path | What it does |
|---|---|---|
| POST | `/users` | Create a user |
| GET | `/users` | List all users |
| GET | `/users/{userId}` | Get one user with their ratings and hotels |
| POST | `/hotels` | Create a hotel |
| GET | `/hotels` | List all hotels |
| GET | `/hotels/{hotelId}` | Get one hotel |
| POST | `/ratings` | Create a rating |
| GET | `/ratings` | List all ratings |
| GET | `/ratings/users/{userId}` | List the ratings by one user |
| GET | `/ratings/hotels/{hotelId}` | List the ratings of one hotel |

Example body for `POST /users`:

```json
{
  "name": "Rohan",
  "email": "rohan@example.com",
  "about": "Likes hotels near the sea"
}
```

Example body for `POST /hotels`:

```json
{
  "name": "Sea View",
  "location": "Goa",
  "about": "Rooms with a view of the beach"
}
```

Example body for `POST /ratings`:

```json
{
  "userId": "id-of-the-user",
  "hotelId": "id-of-the-hotel",
  "rating": 5,
  "feedback": "Very clean rooms"
}
```

## Next step

- Login and security with Keycloak
