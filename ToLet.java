// src/com/bookingapp/model/ToLet.java
package com.bookingapp.model;

import java.time.LocalDate;

public class ToLet extends Venue {

    public ToLet(int id, String name, String location, double price, int capacity) {
        super(id, name, location, price, capacity);
    }

    @Override
    public double calculateFinalPrice(LocalDate date) {
        // Example: Flat monthly rent
        return getPrice();
    }
}
