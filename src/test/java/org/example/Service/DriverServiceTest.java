package org.example.Service;

import org.example.Entity.Ride;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DriverServiceTest {

    @Test
    void testAddAndFindRide() {
        DriverService ds = new DriverService();
        Ride ride = new Ride("Driver1", "Chennai", "Bangalore", "2025-12-01", "10:00", 3, 500);
        ds.addRide(ride);

        Ride found = ds.findRideById(ride.getRideId());
        assertNotNull(found);
        assertEquals("Bangalore", found.getDestination());
    }

    @Test
    void testDeleteRide() {
        DriverService ds = new DriverService();
        Ride ride = new Ride("Driver1", "Chennai", "Bangalore", "2025-12-01", "10:00", 3, 500);
        ds.addRide(ride);

        ds.deleteRide(ride.getRideId());
        assertNull(ds.findRideById(ride.getRideId()));
    }

    @Test
    void testUpdateRide() {
        DriverService ds = new DriverService();
        Ride ride = new Ride("Driver1", "Chennai", "Bangalore", "2025-12-01", "09:00", 2, 450);
        ds.addRide(ride);

        ds.updateRide(ride.getRideId(), "Chennai", "Coimbatore", "2025-12-02", "11:00", 4, 600);
        Ride updated = ds.findRideById(ride.getRideId());
        assertEquals("Coimbatore", updated.getDestination());
        assertEquals(4, updated.getSeatsAvailable());
        assertEquals(600, updated.getFare());
    }
}
