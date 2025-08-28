// src/com/bookingapp/model/Workspace.java
package com.bookingapp.model;

import java.time.LocalDate;

public class Workspace extends Venue {

    public Workspace(int id, String name, String location, double price, int capacity) {
        super(id, name, location, price, capacity);
    }

    @Override
    public double calculateFinalPrice(LocalDate date) {
        // Example: Flat per-hour pricing (assume 8-hour block/day)
        return getPrice() * 8;
    }
}
