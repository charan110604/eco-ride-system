package org.example.Service;

import org.example.Entity.Ride;
import org.example.Entity.Booking;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class RiderService {
    private final List<Booking> bookings;

    public RiderService() {
        bookings = new ArrayList<>();
    }

    public void searchRides(List<Ride> rides, String source, String destination) {
        Predicate<Ride> filter = r -> r.getSource().equalsIgnoreCase(source)
                && r.getDestination().equalsIgnoreCase(destination)
                && r.getSeatsAvailable() > 0;

        List<Ride> results = rides.stream()
                .filter(filter)
                .collect(Collectors.toList());

        if (results.isEmpty()) {
            System.out.println("❌ No matching rides found!");
        } else {
            results.forEach(r -> System.out.println(r + "\n"));
        }
    }

    public void bookRide(String riderName, Ride ride, int seats,double fare) {
        try {
            if (riderName == null || riderName.trim().isEmpty()) {
                throw new IllegalArgumentException("Rider name cannot be empty.");
            }
            if (ride == null) {
                throw new IllegalArgumentException("Ride cannot be null.");
            }
            if (seats <= 0) {
                throw new IllegalArgumentException("Seats to book must be positive.");
            }
            if (ride.getSeatsAvailable() < seats) {
                throw new IllegalArgumentException("Not enough seats available.");
            }

            ride.reduceSeats(seats);
            Booking booking = new Booking(riderName.trim(), ride, seats, fare);
            bookings.add(booking);
            ride.getBookings().add(booking);

            System.out.println("✅ Ride booked successfully!");
            System.out.println("Rider: " + riderName);
            System.out.println("Seats Booked: " + seats);
            System.out.println("Total Fare: ₹" + booking.getTotalFare());
        } catch (Exception e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    public void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings yet!");
            return;
        }
        bookings.forEach(b -> System.out.println(b + "\n"));
    }

    public List<Booking> getBookings() {
        return bookings;
    }

}