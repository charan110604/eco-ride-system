package org.example.Entity;

import java.util.ArrayList;
import java.util.List;

public class Ride {
    private static int idCounter = 1;

    private final int rideId;
    private String driverName;
    private String source;
    private String destination;
    private String date;
    private String time;
    private int seatsAvailable;
    private double fare;
    private final List<Booking> bookings;

    public Ride(String driverName, String source, String destination, String date, String time, int seatsAvailable, double fare) {
        validateString(driverName, "Driver name");
        validateString(source, "Source");
        validateString(destination, "Destination");
        validateString(date, "Date");
        validateString(time, "Time");
        if (seatsAvailable <= 0 || fare <= 0) {
            throw new IllegalArgumentException("Invalid Input: seats and fare must be positive");
        }
        this.rideId = idCounter++;
        this.driverName = driverName;
        this.source = source;
        this.destination = destination;
        this.date = date;
        this.time = time;
        this.seatsAvailable = seatsAvailable;
        this.fare = fare;
        this.bookings = new ArrayList<>();
    }

    public int getRideId() { return rideId; }
    public String getDriverName() { return driverName; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public int getSeatsAvailable() { return seatsAvailable; }
    public double getFare() { return fare; }
    public List<Booking> getBookings() { return bookings; }

    public void updateRide(String source, String destination, String date, String time, int seats, double fare) {
        validateString(source, "Source");
        validateString(destination, "Destination");
        validateString(date, "Date");
        validateString(time, "Time");
        if (seats <= 0 || fare <= 0) {
            throw new IllegalArgumentException("Invalid Ride details: seats and fare must be positive");
        }
        this.source = source;
        this.destination = destination;
        this.date = date;
        this.time = time;
        this.seatsAvailable = seats;
        this.fare = fare;
    }

    public void reduceSeats(int seatsBooked) {
        if (seatsBooked <= 0) {
            throw new IllegalArgumentException("Seats booked must be positive");
        }
        if (seatsBooked > seatsAvailable) {
            throw new IllegalArgumentException("Not enough seats available");
        }
        seatsAvailable -= seatsBooked;
    }

    @Override
    public String toString() {
        return "Ride ID: " + rideId +
                "\nDriver: " + driverName +
                "\nSource: " + source +
                "\nDestination: " + destination +
                "\nDate: " + date +
                "\nTime: " + time +
                "\nSeats Available: " + seatsAvailable +
                "\nFare per Seat: ₹" + fare;
    }

    private void validateString(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be empty");
        }
    }
}