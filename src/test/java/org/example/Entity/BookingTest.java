package org.example.Entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BookingTest {

    @Test
    void testBookingFareCalculation() {
        Ride ride = new Ride("Driver1", "Chennai", "Bangalore", "2025-12-01", "10:00", 5, 500);
        Booking booking = new Booking("Charan", ride, 2,1000);
        assertEquals(1000, booking.getTotalFare());
        assertEquals(2, booking.getSeatsBooked());
    }

    @Test
    void testInvalidBookingSeats() {
        Ride ride = new Ride("Driver1", "Chennai", "Bangalore", "2025-12-01", "10:00", 5, 500);
        assertThrows(IllegalArgumentException.class, () -> new Booking("Charan", ride, 0,0));
        assertThrows(IllegalArgumentException.class, () -> new Booking("", ride, 1,300));
        assertThrows(IllegalArgumentException.class, () -> new Booking("Charan", null, 1,800));
    }
}
