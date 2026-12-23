package com.example.movie_booking;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BookingService {
    private final BookingRepository bookings;
    private final BookingSeatRepository seats;
    private final ShowtimeRepository showtimes;

    public BookingService(BookingRepository bookings, BookingSeatRepository seats,
                          ShowtimeRepository showtimes) {
        this.bookings = bookings;
        this.seats = seats;
        this.showtimes = showtimes;
    }

    @Transactional
    public Long book(BookingRequest request) {
        if (!showtimes.existsById(request.showtimeId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Show not found");
        }
        Booking booking = bookings.save(
                new Booking(request.showtimeId(), request.customerName()));
        for (String seat : request.seats()) {
            seats.save(new BookingSeat(booking.getId(), request.showtimeId(), seat));
        }
        return booking.getId();
    }
}