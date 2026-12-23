package com.example.movie_booking;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
public class MovieController {
    private final MovieRepository repository;

    public MovieController(MovieRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/movies")
    public List<Movie> getMovies() {
        return repository.findAll();
    }
}