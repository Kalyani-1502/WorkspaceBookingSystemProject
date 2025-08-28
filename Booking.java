// src/com/bookingapp/model/Booking.java
package com.bookingapp.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Booking {
    private String bookingId;
    private Venue venue;
    private User user;
    private LocalDate date;
    private double amount;   // final amount charged
    private String status;   // "CONFIRMED" / "CANCELLED"

    private static final DateTimeFormatter DF = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Booking(String bookingId, Venue venue, User user, LocalDate date, double amount) {
        this.bookingId = bookingId;
        this.venue = venue;
        this.user = user;
        this.date = date;
        this.amount = amount;
        this.status = "CONFIRMED";
    }

    public String getBookingId() { return bookingId; }
    public Venue getVenue() { return venue; }
    public User getUser() { return user; }
    public LocalDate getDate() { return date; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }

    public void cancel() {
        this.status = "CANCELLED";
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | %s | ₹%.2f",
                bookingId,
                venue.getName(),
                user.getName(),
                date.format(DF),
                amount);
    }
}
