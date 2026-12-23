package com.example.movie_booking;

import jakarta.persistence.*;

@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long showtimeId;
    private String customerName;

    protected Booking() {}

    public Booking(Long showtimeId, String customerName) {
        this.showtimeId = showtimeId;
        this.customerName = customerName;
    }

    public Long getId() { return id; }
}