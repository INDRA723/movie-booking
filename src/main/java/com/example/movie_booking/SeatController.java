package com.example.movie_booking;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
public class SeatController {
    private final BookingSeatRepository repository;

    public SeatController(BookingSeatRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/showtimes/{id}/seats")
    public List<String> getBookedSeats(@PathVariable("id") Long id) {
        return repository.findByShowtimeId(id)
                .stream()
                .map(BookingSeat::getSeatNo)
                .toList();
    }
}