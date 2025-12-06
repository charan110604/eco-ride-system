package org.example.Service;

import org.example.Entity.Ride;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RiderServiceTest {

    @Test
    void testSuccessfulBookingAndSeatReduction() {
        RiderService rs = new RiderService();
        Ride ride = new Ride("Driver1", "Chennai", "Bangalore", "2025-12-01", "10:00", 3, 500);

        rs.bookRide("Charan", ride, 2,1000);
        assertEquals(1, ride.getSeatsAvailable());
        assertFalse(rs.getBookings().isEmpty());
        assertEquals(1000, rs.getBookings().get(0).getTotalFare());
    }

    @Test
    void testBookingFailsWhenNotEnoughSeats() {
        RiderService rs = new RiderService();
        Ride ride = new Ride("Driver1", "Chennai", "Bangalore", "2025-12-01", "10:00", 1, 500);

        rs.bookRide("Charan", ride, 2,800);
        assertEquals(1, ride.getSeatsAvailable());
        assertTrue(rs.getBookings().isEmpty());
    }

    @Test
    void testSearchFiltersBySourceAndDestination() {
        RiderService rs = new RiderService();
        DriverService ds = new DriverService();

        ds.addRide(new Ride("D1", "Chennai", "Bangalore", "2025-12-01", "10:00", 3, 500));
        ds.addRide(new Ride("D2", "Chennai", "Coimbatore", "2025-12-01", "08:00", 2, 400));

        rs.searchRides(ds.getRides(), "Chennai", "Bangalore");
    }
}
