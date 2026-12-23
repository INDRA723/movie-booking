package com.example.movie_booking;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "showtimes")
public class Showtime {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long movieId;
    private LocalDateTime startTime;
    private BigDecimal price;

    public Long getId() { return id; }
    public Long getMovieId() { return movieId; }
    public LocalDateTime getStartTime() { return startTime; }
    public BigDecimal getPrice() { return price; }
}