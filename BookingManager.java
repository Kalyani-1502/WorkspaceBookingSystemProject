// src/com/bookingapp/manager/BookingManager.java
package com.bookingapp.manager;

import com.bookingapp.factory.VenueFactory;
import com.bookingapp.model.*;
import com.bookingapp.exceptions.AlreadyBookedException;
import com.bookingapp.exceptions.VenueNotFoundException;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class BookingManager {
    private static BookingManager instance;

    private final List<Venue> venues = new ArrayList<>();
    private final Map<String, Booking> bookings = new LinkedHashMap<>();
    private final AtomicInteger bookingSeq = new AtomicInteger(101);
    private final AtomicInteger venueSeq = new AtomicInteger(1);
    private final AtomicInteger userSeq = new AtomicInteger(1);

    private static final DateTimeFormatter DF = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final String VENUE_FILE = "venues.txt";
    private static final String BOOKING_FILE = "bookings.txt";

    private BookingManager() {}

    public static BookingManager getInstance() {
        if (instance == null) instance = new BookingManager();
        return instance;
    }

    // ID generators
    public String nextBookingId() { return "BK" + bookingSeq.getAndIncrement(); }
    public int nextVenueId() { return venueSeq.getAndIncrement(); }
    public int nextUserId() { return userSeq.getAndIncrement(); }

    // Venue management
    public void addVenue(Venue v) {
        venues.add(v);
    }

    public List<Venue> getVenues() {
        return Collections.unmodifiableList(venues);
    }

    public Optional<Venue> findVenueById(int id) {
        return venues.stream().filter(v -> v.getId() == id).findFirst();
    }

    public List<Venue> search(String keyword) {
        String k = keyword == null ? "" : keyword.toLowerCase();
        return venues.stream()
                .filter(v -> v.getName().toLowerCase().contains(k)
                          || v.getLocation().toLowerCase().contains(k)
                          || v.getClass().getSimpleName().toLowerCase().contains(k))
                .collect(Collectors.toList());
    }

    public boolean isAlreadyBooked(Venue v, LocalDate d) {
        return v.getBookedDates().contains(d);
    }

    // Booking operations
    public Booking addBooking(Venue v, User u, LocalDate d) throws AlreadyBookedException {
        if (isAlreadyBooked(v, d)) {
            throw new AlreadyBookedException(v.getName() + " is already booked for " + d.format(DF));
        }
        // Calculate amount
        double amount = v.calculateFinalPrice(d);
        // Guarded call to mark venue booked
        v.book(d); // Venue.book will add date
        String bid = nextBookingId();
        Booking b = new Booking(bid, v, u, d, amount);
        bookings.put(bid, b);
        return b;
    }

    public void cancelBooking(String bookingId) throws VenueNotFoundException {
        Booking b = bookings.get(bookingId);
        if (b == null) throw new VenueNotFoundException("Booking not found: " + bookingId);
        if ("CANCELLED".equalsIgnoreCase(b.getStatus())) return;
        // remove booking date from venue
        b.getVenue().cancelBooking(b.getDate());
        b.cancel();
    }

    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings.values());
    }

    public Optional<Booking> findBookingById(String id) {
        return Optional.ofNullable(bookings.get(id));
    }

    // Persistence (simple CSV-like)
    public void saveToFile() {
        saveVenues();
        saveBookings();
    }

    public void loadFromFile() {
        loadVenues();
        loadBookings();
    }

    private void saveVenues() {
        List<String> lines = new ArrayList<>();
        for (Venue v : venues) {
            // type,id,name,location,price,capacity,bookedDates(semi-colon)
            String type = v.getClass().getSimpleName();
            String booked = v.getBookedDates().stream()
                    .map(d -> d.format(DF)).collect(Collectors.joining(";"));
            String line = String.join(",",
                    type,
                    String.valueOf(v.getId()),
                    escape(v.getName()),
                    escape(v.getLocation()),
                    String.valueOf(v.getPrice()),
                    String.valueOf(v.getCapacity()),
                    booked);
            lines.add(line);
        }
        try {
            Files.write(Path.of(VENUE_FILE), lines);
        } catch (IOException e) {
            System.out.println("[WARN] Could not save venues: " + e.getMessage());
        }
    }

    private void loadVenues() {
        venues.clear();
        Path p = Path.of(VENUE_FILE);
        if (!Files.exists(p)) return;
        try {
            List<String> lines = Files.readAllLines(p);
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] parts = splitCsv(line, 7);
                String type = parts[0];
                int id = Integer.parseInt(parts[1]);
                String name = unescape(parts[2]);
                String loc = unescape(parts[3]);
                double price = Double.parseDouble(parts[4]);
                int cap = Integer.parseInt(parts[5]);
                Venue v = VenueFactory.createVenue(type, id, name, loc, price, cap);
                // set booked dates if present
                if (!parts[6].isEmpty()) {
                    String[] dates = parts[6].split(";");
                    for (String d : dates) {
                        v.getBookedDates().add(LocalDate.parse(d, DF));
                    }
                }
                venues.add(v);
                // ensure venueSeq progresses
                if (id >= venueSeq.get()) venueSeq.set(id + 1);
            }
        } catch (IOException e) {
            System.out.println("[WARN] Could not load venues: " + e.getMessage());
        }
    }

    private void saveBookings() {
        List<String> lines = new ArrayList<>();
        for (Booking b : bookings.values()) {
            // bookingId,venueId,userName,userEmail,date,amount,status
            String line = String.join(",",
                    b.getBookingId(),
                    String.valueOf(b.getVenue().getId()),
                    escape(b.getUser().getName()),
                    escape(b.getUser().getEmail()),
                    b.getDate().format(DF),
                    String.valueOf(b.getAmount()),
                    b.getStatus());
            lines.add(line);
        }
        try {
            Files.write(Path.of(BOOKING_FILE), lines);
        } catch (IOException e) {
            System.out.println("[WARN] Could not save bookings: " + e.getMessage());
        }
    }

    private void loadBookings() {
        bookings.clear();
        Path p = Path.of(BOOKING_FILE);
        if (!Files.exists(p)) return;
        try {
            List<String> lines = Files.readAllLines(p);
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] parts = splitCsv(line, 7);
                String bid = parts[0];
                int venueId = Integer.parseInt(parts[1]);
                String uname = unescape(parts[2]);
                String uemail = unescape(parts[3]);
                LocalDate d = LocalDate.parse(parts[4], DF);
                double amount = Double.parseDouble(parts[5]);
                String status = parts[6];

                Optional<Venue> ov = findVenueById(venueId);
                if (ov.isEmpty()) {
                    System.out.println("[WARN] Booking references unknown venue id: " + venueId);
                    continue;
                }
                Venue v = ov.get();
                User u = new User(nextUserId(), uname, uemail);
                Booking b = new Booking(bid, v, u, d, amount);
                if ("CANCELLED".equalsIgnoreCase(status)) b.cancel();
                else v.getBookedDates().add(d); // ensure venue knows its booked date
                bookings.put(bid, b);
                // ensure booking seq advances if needed
                try {
                    int num = Integer.parseInt(bid.replaceAll("\\D+", ""));
                    if (num >= bookingSeq.get()) bookingSeq.set(num + 1);
                } catch (Exception ignored) {}
            }
        } catch (IOException e) {
            System.out.println("[WARN] Could not load bookings: " + e.getMessage());
        }
    }

    // small CSV helpers (no robust CSV lib to keep project simple)
    private static String escape(String s) {
        if (s == null) return "";
        return s.replace(",", "\\,");
    }
    private static String unescape(String s) {
        if (s == null) return "";
        return s.replace("\\,", ",");
    }
    private static String[] splitCsv(String line, int expected) {
        // naive split that respects escaped commas
        List<String> parts = new ArrayList<>();
        StringBuilder cur = new StringBuilder();
        boolean esc = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '\\' && i + 1 < line.length() && line.charAt(i + 1) == ',') {
                cur.append(',');
                i++; // skip escaped comma
                continue;
            }
            if (c == ',') {
                parts.add(cur.toString());
                cur.setLength(0);
            } else {
                cur.append(c);
            }
        }
        parts.add(cur.toString());
        while (parts.size() < expected) parts.add("");
        return parts.toArray(new String[0]);
    }
}
