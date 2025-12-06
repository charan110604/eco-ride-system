package org.example.Service;

import org.example.Entity.Ride;
import java.util.ArrayList;
import java.util.List;

public class DriverService {
    private final List<Ride> rides;

    public DriverService() {
        rides = new ArrayList<>();
    }

    public void addRide(Ride ride) {
        rides.add(ride);
        System.out.println("✅ Ride added successfully! (ID: " + ride.getRideId() + ")");
    }

    public void viewRides() {
        if (rides.isEmpty()) {
            System.out.println("No rides available!");
            return;
        }
        rides.forEach(r -> System.out.println(r + "\n"));
    }

    public void updateRide(int rideId, String source, String destination, String date, String time, int seats, double fare) {
        Ride ride = findRideById(rideId);
        if (ride != null) {
            ride.updateRide(source, destination, date, time, seats, fare);
            System.out.println("✅ Ride updated successfully!");
        } else {
            System.out.println("❌ Ride not found!");
        }
    }

    public void deleteRide(int rideId) {
        Ride ride = findRideById(rideId);
        if (ride != null) {
            rides.remove(ride);
            System.out.println("✅ Ride deleted successfully!");
        } else {
            System.out.println("❌ Ride not found!");
        }
    }

    public Ride findRideById(int rideId) {
        return rides.stream().filter(r -> r.getRideId() == rideId).findFirst().orElse(null);
    }

    public List<Ride> getRides() {
        return rides;
    }
}
