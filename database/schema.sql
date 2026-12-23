CREATE DATABASE movie_booking;
USE movie_booking;

CREATE TABLE movies (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    duration_min INT NOT NULL
);

CREATE TABLE showtimes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    movie_id BIGINT NOT NULL,
    start_time DATETIME NOT NULL,
    price DECIMAL(8,2) NOT NULL,
    FOREIGN KEY (movie_id) REFERENCES movies(id)
);

CREATE TABLE bookings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    showtime_id BIGINT NOT NULL,
    customer_name VARCHAR(100) NOT NULL,
    booked_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (showtime_id) REFERENCES showtimes(id)
);

CREATE TABLE booking_seats (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    booking_id BIGINT NOT NULL,
    showtime_id BIGINT NOT NULL,
    seat_no VARCHAR(5) NOT NULL,
    FOREIGN KEY (booking_id) REFERENCES bookings(id),
    FOREIGN KEY (showtime_id) REFERENCES showtimes(id),
    UNIQUE (showtime_id, seat_no)
);

INSERT INTO movies (title, duration_min) VALUES
('Sample Movie', 150), ('Space Journey', 135), ('The Last Train', 120);

INSERT INTO showtimes (movie_id, start_time, price) VALUES
(1, '2026-12-25 18:00:00', 200),
(2, '2026-12-26 15:00:00', 180),
(3, '2026-12-26 21:00:00', 220);