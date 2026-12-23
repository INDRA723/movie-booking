package com.example.movie_booking;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class BookingController {
    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping("/bookings")
    public ResponseEntity<String> book(@Valid @RequestBody BookingRequest request) {
        try {
            Long id = service.book(request);
            return ResponseEntity.status(HttpStatus.CREATED).body("Booked! ID: " + id);
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Seat already booked");
        }
    }
}