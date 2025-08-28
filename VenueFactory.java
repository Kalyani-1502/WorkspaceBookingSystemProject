// src/com/bookingapp/factory/VenueFactory.java
package com.bookingapp.factory;

import com.bookingapp.model.*;

public class VenueFactory {
    public static Venue createVenue(String type, int id, String name,
                                    String location, double price, int capacity) {
        switch (type.toLowerCase()) {
            case "functionhall":
                return new FunctionHall(id, name, location, price, capacity);
            case "workspace":
                return new Workspace(id, name, location, price, capacity);
            case "tolet":
                return new ToLet(id, name, location, price, capacity);
            default:
                throw new IllegalArgumentException("Unknown venue type: " + type);
        }
    }
}
