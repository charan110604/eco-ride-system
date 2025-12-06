package org.example.Entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RideTest {

    @Test
    void testValidRideCreation() {
        Ride ride = new Ride("Driver1", "Chennai", "Bangalore", "2025-12-01", "10:00", 3, 500);
        assertEquals("Driver1", ride.getDriverName());
        assertEquals(3, ride.getSeatsAvailable());
        assertEquals(500, ride.getFare());
    }

    @Test
    void testInvalidRideCreation() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Ride("Driver2", "Chennai", "Hyderabad", "2025-12-01", "12:00", -2, 400);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Ride("Driver2", "Chennai", "Hyderabad", "2025-12-01", "12:00", 2, 0);
        });
    }

    @Test
    void testUpdateRide() {
        Ride ride = new Ride("Driver1", "Chennai", "Bangalore", "2025-12-01", "10:00", 3, 500);
        ride.updateRide("Chennai", "Coimbatore", "2025-12-02", "11:00", 4, 600);
        assertEquals("Coimbatore", ride.getDestination());
        assertEquals(4, ride.getSeatsAvailable());
        assertEquals(600, ride.getFare());
    }

    @Test
    void testReduceSeats() {
        Ride ride = new Ride("Driver1", "Chennai", "Bangalore", "2025-12-01", "10:00", 3, 500);
        ride.reduceSeats(2);
        assertEquals(1, ride.getSeatsAvailable());
        assertThrows(IllegalArgumentException.class, () -> ride.reduceSeats(2));
    }
}
