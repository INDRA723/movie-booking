package com.example.movie_booking;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
public class ShowtimeController {
    private final ShowtimeRepository repository;

    public ShowtimeController(ShowtimeRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/movies/{id}/showtimes")
    public List<Showtime> getShowtimes(@PathVariable("id") Long id) {
        return repository.findByMovieId(id);
    }
}