// src/com/bookingapp/interfaces/Bookable.java
package com.bookingapp.interfaces;

import java.time.LocalDate;

public interface Bookable {
    boolean book(LocalDate date);
    boolean cancelBooking(LocalDate date);
}