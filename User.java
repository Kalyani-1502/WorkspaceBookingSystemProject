// src/com/bookingapp/model/User.java
package com.bookingapp.model;

import com.bookingapp.interfaces.Searchable;
import java.util.ArrayList;
import java.util.List;

public class User implements Searchable {
    private int id;
    private String name;
    private String email;

    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    @Override
    public List<Venue> search(String keyword) {
        System.out.println("User " + name + " is searching for: " + keyword);
        // A user class doesn't manage venues, so it can return an empty list.
        return new ArrayList<>(); 
    }
}