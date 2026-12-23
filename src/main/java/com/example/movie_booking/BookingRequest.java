package com.example.movie_booking;
import jakarta.validation.constraints.*;
import java.util.List;

public record BookingRequest(
        @NotNull Long showtimeId,
        @NotBlank @Size(max = 100) String customerName,
        @NotEmpty List<@NotBlank @Size(max = 5) String> seats) {
}