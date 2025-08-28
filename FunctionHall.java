// src/com/bookingapp/model/FunctionHall.java
package com.bookingapp.model;

import java.time.LocalDate;

public class FunctionHall extends Venue {

    public FunctionHall(int id, String name, String location, double price, int capacity) {
        super(id, name, location, price, capacity);
    }

    @Override
    public double calculateFinalPrice(LocalDate date) {
        // Example: weekends cost 20% more
        switch (date.getDayOfWeek()) {
            case SATURDAY:
            case SUNDAY:
                return getPrice() * 1.2;
            default:
                return getPrice();
        }
    }
}
