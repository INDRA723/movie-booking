# movie-booking
# CineBook - Movie Ticket Booking

Book movie tickets by choosing a movie, show time and seats.

**Live demo:** https://movie-booking-1-spxl.onrender.com
(Free hosting: the first visit may take about a minute.)

## Screenshots
![Home page](screenshots/home.png)
![Seat selection](screenshots/seats.png)

## Features
- Browse movies and show times
- Visual seat map with booked and selected seats
- Book multiple seats at once
- Double booking is prevented by a unique constraint
- A failed booking rolls back completely (`@Transactional`)

## Tech Stack
Java 25, Spring Boot, Spring Data JPA, MySQL / TiDB Cloud,
HTML, CSS, JavaScript, Docker, Render

## API
| Method | Endpoint | Description |
|---|---|---|
| GET | `/movies` | List movies |
| GET | `/movies/{id}/showtimes` | Show times of a movie |
| GET | `/showtimes/{id}/seats` | Booked seats |
| POST | `/bookings` | Book seats |

Sample request for `POST /bookings`:
```json
{ "showtimeId": 1, "customerName": "Demo User", "seats": ["B1", "B2"] }
```

## Run Locally
1. Run `database/schema.sql` in MySQL.
2. Set the `DB_PASSWORD` environment variable (and `DB_USER` if it isn't `root`).
3. Run `.\mvnw spring-boot:run`
4. Open http://localhost:8080
