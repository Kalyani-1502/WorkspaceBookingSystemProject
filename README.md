 					Smart Venue & Workspace Booking System 
=====================================================================================================================

1. Project Overview
====================================
The Smart Venue & Workspace Booking System is a Java-based console application for managing and booking various types of venues, including function halls, workspaces, and rental properties. It provides a simple, yet robust platform for users to search for available spaces, book them, and manage their reservations. The system is designed with core Object-Oriented Programming (OOP) principles and common design patterns to ensure a clean, maintainable, and scalable codebase.

2. Key Features
=========================================
1. Search Functionality:** Find venues by location, type, or price.
2. Booking Management:** Book venues for a specific date and generate a simple receipt.
3. Conflict Prevention:** Custom exceptions prevent double booking of venues.
4. Cancellation:** Easily cancel a booking to free up the venue for others.
5. Data Persistence:** Saves all venue and booking data to local files (`venues.txt`, `bookings.txt`) to maintain state              	between application runs.
6. OOP & Design Patterns:** Implemented using Abstraction, Inheritance, Encapsulation, and Polymorphism, along with the Factory and Singleton design patterns.

3. Setup & How to Run
===========================================
1.  **Compile the Java Code:**
    Ensure you have the Java Development Kit (JDK) installed. Navigate to the `src` directory and compile the files.
    ```bash
    javac com/bookingapp/main/Application.java
    ```
2.  **Run the Application:**
    Execute the main class from the `src` directory.
    ```bash
    java com.bookingapp.main.Application
    ```

4. Project Structure
==================================================

### Project Structure
The project follows a standard package-based structure for better organization:
src/
└── com.bookingapp/
     ├── main/Application.java
	 ├── model/
	          ├──Venue.java
                  ├──FunctionHall.java
	          ├──Workspace.java
		  ├──ToLet
                  ├──Booking
                  ├──User
        ├── factory/
		  ├──VenueFactory.java
        ├── manager/
	         ├──BookingManager.java
        ├── interfaces/
                 ├──Bookable.java
                 ├──Searchable.java
	├── exceptions/
                 ├── VenueNotFoundException.java
                 ├── AlreadyBookedException.java


#### 6. Pseudocode:
1) AlreadyBookedException.java
package com.bookingapp.exceptions;

public class AlreadyBookedException extends Exception{
	public AlreadyBookedException(String msg) {
		super(msg);
	}

}

2)VenueNotFoundException.java
package com.bookingapp.exceptions;

public class VenueNotFoundException extends Exception {
	public VenueNotFoundException(String msg) {
		super(msg);
	}

}

3)


### 7. 
=== Smart Venue & Workspace Booking System ===
1. Add Venues (Bulk)
2. List All Venues
3. Search Venues (location/type/name)
4. Book a Venue
5. Cancel a Booking
6. Show All Bookings
7. Save & Exit
Choose: 6
(no bookings)

=== Smart Venue & Workspace Booking System ===
1. Add Venues (Bulk)
2. List All Venues
3. Search Venues (location/type/name)
4. Book a Venue
5. Cancel a Booking
6. Show All Bookings
7. Save & Exit
Choose: 2
[1] Grand Palace | Hyderabad | ₹50000.00 | Capacity: 500
[2] CoWork Hub | Bangalore | ₹500.00 | Capacity: 20
[3] TechPark Office | Chennai | ₹100000.00 | Capacity: 50
[4] Kalyani | Banglore | ₹50000.00 | Capacity: 65
[5] maheshwari | mumbai | ₹40000.00 | Capacity: 78
[6] yogitha | pune | ₹45000.00 | Capacity: 78
[7] hemalatha | mumbai | ₹79800.00 | Capacity: 789

=== Smart Venue & Workspace Booking System ===
1. Add Venues (Bulk)
2. List All Venues
3. Search Venues (location/type/name)
4. Book a Venue
5. Cancel a Booking
6. Show All Bookings
7. Save & Exit
Choose: 
