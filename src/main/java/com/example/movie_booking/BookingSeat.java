package com.example.movie_booking;

import jakarta.persistence.*;

@Entity
@Table(name = "booking_seats")
public class BookingSeat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bookingId;
    private Long showtimeId;
    private String seatNo;
    
        protected BookingSeat() {}

    public BookingSeat(Long bookingId, Long showtimeId, String seatNo) {
        this.bookingId = bookingId;
        this.showtimeId = showtimeId;
        this.seatNo = seatNo;
    }
    public String getSeatNo() { return seatNo; }
}