package org.example.Entity;

public class Booking {
    private final String riderName;
    private final Ride ride;
    private final int seatsBooked;
    private final double totalFare;

    public Booking(String riderName,Ride ride,int seatsBooked,double totalFare){
        if(riderName == null || riderName.trim().isEmpty()){
            throw new IllegalArgumentException("Rider name cannot be empty");
        }
        if(ride == null){
            throw new IllegalArgumentException("Ride cannot be null");
        }
        if(seatsBooked <= 0){
            throw new IllegalArgumentException("Seats booked must be Positive");
        }
        this.riderName = riderName.trim();
        this.ride = ride;
        this.seatsBooked = seatsBooked;
        this.totalFare = ride.getFare() * seatsBooked;
    }

    public String getRiderName() { return riderName; }
    public Ride getRide() { return ride; }
    public int getSeatsBooked() { return seatsBooked; }
    public double getTotalFare() { return totalFare; }

    public String summary() {
        return "Rider: " + riderName +
                ", Seats: " + seatsBooked +
                ", Total Fare: ₹" + totalFare +
                ", Ride ID: " + ride.getRideId();
    }

    @Override
    public String toString() {
        return "Rider: " + riderName +
                "\nSeats Booked: " + seatsBooked +
                "\nTotal Fare: ₹" + totalFare +
                "\nRide Details:\n" + ride.toString();
    }

}
