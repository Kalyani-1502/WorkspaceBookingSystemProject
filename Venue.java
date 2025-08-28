// src/com/bookingapp/model/Venue.java
package com.bookingapp.model;

import com.bookingapp.interfaces.Bookable;
import com.bookingapp.exceptions.AlreadyBookedException;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public abstract class Venue implements Bookable {
    private int id;
    private String name;
    private String location;
    private double price;
    private int capacity;
    private Set<LocalDate> bookedDates = new HashSet<>();

    public Venue(int id, String name, String location, double price, int capacity) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.price = price;
        this.capacity = capacity;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public double getPrice() { return price; }
    public int getCapacity() { return capacity; }
    public Set<LocalDate> getBookedDates() { return bookedDates; }

    public abstract double calculateFinalPrice(LocalDate date);

    @Override
    public boolean book(LocalDate date) {
        if (bookedDates.contains(date)) {
            throw new RuntimeException("Already booked: " + date);
        }
        return bookedDates.add(date);
    }

    @Override
    public boolean cancelBooking(LocalDate date) {
        return bookedDates.remove(date);
    }

    @Override
    public String toString() {
        return String.format("[%d] %s | %s | ₹%.2f | Capacity: %d",
                id, name, location, price, capacity);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Venue)) return false;
        Venue v = (Venue) o;
        return id == v.id && Objects.equals(name, v.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}
