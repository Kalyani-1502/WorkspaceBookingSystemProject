// src/com/bookingapp/main/Application.java
package com.bookingapp.main;

import com.bookingapp.factory.VenueFactory;
import com.bookingapp.manager.BookingManager;
import com.bookingapp.model.*;
import com.bookingapp.exceptions.AlreadyBookedException;
import com.bookingapp.exceptions.VenueNotFoundException;
import com.bookingapp.util.InputUtil;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class Application {

    public static void main(String[] args) {
        BookingManager mgr = BookingManager.getInstance();
        // load persisted data if any
        mgr.loadFromFile();
        seedSampleDataIfEmpty(mgr);

        while (true) {
            printMenu();
            int ch = InputUtil.readInt("Choose: ");
            try {
                switch (ch) {
                    case 1 -> addVenuesBulk(mgr);
                    case 2 -> listVenues(mgr);
                    case 3 -> searchVenues(mgr);
                    case 4 -> bookFlow(mgr);
                    case 5 -> cancelFlow(mgr);
                    case 6 -> showBookings(mgr);
                    case 7 -> {
                        mgr.saveToFile();
                        System.out.println("Saved. Bye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (AlreadyBookedException abe) {
                System.out.println("[ERROR] AlreadyBookedException: " + abe.getMessage());
            } catch (VenueNotFoundException vnfe) {
                System.out.println("[ERROR] VenueNotFoundException: " + vnfe.getMessage());
            } catch (Exception ex) {
                System.out.println("[ERROR] " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Smart Venue & Workspace Booking System ===");
        System.out.println("1. Add Venues (Bulk)");
        System.out.println("2. List All Venues");
        System.out.println("3. Search Venues (location/type/name)");
        System.out.println("4. Book a Venue");
        System.out.println("5. Cancel a Booking");
        System.out.println("6. Show All Bookings");
        System.out.println("7. Save & Exit");
    }

    private static void addVenuesBulk(BookingManager mgr) {
        int n = InputUtil.readInt("How many venues to add? ");
        for (int i = 1; i <= n; i++) {
            System.out.println("\n# Venue " + i);
            String type = InputUtil.readLine("Type (FunctionHall/Workspace/ToLet): ");
            String name = InputUtil.readLine("Name: ");
            String location = InputUtil.readLine("Location: ");
            double price = InputUtil.readDouble("Base Price: ");
            int capacity = InputUtil.readInt("Capacity: ");
            int id = mgr.nextVenueId();
            Venue v = VenueFactory.createVenue(type, id, name, location, price, capacity);
            mgr.addVenue(v);
            System.out.println("[OK] Added: " + v);
        }
    }

    private static void listVenues(BookingManager mgr) {
        List<Venue> vs = mgr.getVenues();
        if (vs.isEmpty()) {
            System.out.println("(no venues)");
            return;
        }
        vs.forEach(v -> System.out.println(v));
    }

    private static void searchVenues(BookingManager mgr) {
        String key = InputUtil.readLine("Keyword (location/type/name): ");
        List<Venue> results = mgr.search(key);
        if (results.isEmpty()) System.out.println("[INFO] No matches.");
        else results.forEach(System.out::println);
    }

    private static void bookFlow(BookingManager mgr) throws AlreadyBookedException {
        int vid = InputUtil.readInt("Enter Venue ID to book: ");
        Optional<Venue> ov = mgr.findVenueById(vid);
        if (ov.isEmpty()) {
            System.out.println("[ERROR] Venue not found with id: " + vid);
            return;
        }
        Venue v = ov.get();
        String uname = InputUtil.readLine("User name: ");
        String email = InputUtil.readLine("User email: ");
        User u = new User(mgr.nextUserId(), uname, email);
        LocalDate date = InputUtil.readDate("Booking Date");
        Booking b = mgr.addBooking(v, u, date);
        System.out.println("\n[BOOKING SUCCESS]");
        System.out.println("  Booking ID: " + b.getBookingId());
        System.out.println("  Venue: " + v.getName());
        System.out.println("  Date: " + date.format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        System.out.println("  Final Price: ₹" + String.format("%.0f", b.getAmount()));
    }

    private static void cancelFlow(BookingManager mgr) throws VenueNotFoundException {
        String bid = InputUtil.readLine("Enter Booking ID to cancel: ");
        mgr.cancelBooking(bid);
        System.out.println("[CANCEL SUCCESS] Booking " + bid + " cancelled.");
    }

    private static void showBookings(BookingManager mgr) {
        List<Booking> all = mgr.getAllBookings();
        if (all.isEmpty()) {
            System.out.println("(no bookings)");
            return;
        }
        all.forEach(b -> System.out.println(b + " | " + b.getStatus()));
    }

    private static void seedSampleDataIfEmpty(BookingManager mgr) {
        if (!mgr.getVenues().isEmpty()) return;
        mgr.addVenue(VenueFactory.createVenue("FunctionHall", mgr.nextVenueId(), "Grand Palace", "Hyderabad", 50000, 500));
        mgr.addVenue(VenueFactory.createVenue("Workspace", mgr.nextVenueId(), "CoWork Hub", "Bangalore", 500, 20));
        mgr.addVenue(VenueFactory.createVenue("ToLet", mgr.nextVenueId(), "TechPark Office", "Chennai", 100000, 50));
    }
}
