package com.example.movie_booking;

import jakarta.persistence.*;

@Entity
@Table(name = "movies")
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private Integer durationMin;

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public Integer getDurationMin() { return durationMin; }
}