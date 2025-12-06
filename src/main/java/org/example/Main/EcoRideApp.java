package org.example.Main;

import java.util.Scanner;
import org.example.Entity.Ride;
import org.example.Service.DriverService;
import org.example.Service.RiderService;

public class EcoRideApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DriverService ds = new DriverService();
        RiderService rs = new RiderService();

        while (true) {
            System.out.println("\n===== EcoRide Main Menu =====");
            System.out.println("1. Driver");
            System.out.println("2. Rider");
            System.out.println("3. Exit");
            System.out.print("Select Role: ");
            int role = readInt(sc);

            switch (role) {
                case 1 -> driverMenu(sc, ds);
                case 2 -> riderMenu(sc, ds, rs);
                case 3 -> {
                    System.out.println("🚗 Exiting EcoRide. Goodbye!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    private static void driverMenu(Scanner sc, DriverService ds) {
        while (true) {
            System.out.println("\n--- Driver Menu ---");
            System.out.println("1. Add New Ride");
            System.out.println("2. View My Rides");
            System.out.println("3. Update Ride");
            System.out.println("4. Delete Ride");
            System.out.println("5. View My Bookings");
            System.out.println("6. Back");
            System.out.print("Enter choice: ");
            int choice = readInt(sc);

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Driver Name: "); String name = sc.nextLine().trim();
                        System.out.print("Source: "); String src = sc.nextLine().trim();
                        System.out.print("Destination: "); String dest = sc.nextLine().trim();
                        System.out.print("Date (YYYY-MM-DD): "); String date = sc.nextLine().trim();
                        System.out.print("Time (HH:MM): "); String time = sc.nextLine().trim();
                        System.out.print("Seats (positive int): "); int seats = readInt(sc);
                        System.out.print("Fare per seat (positive): "); double fare = readDouble(sc);

                        ds.addRide(new Ride(name, src, dest, date, time, seats, fare));
                    }
                    case 2 -> ds.viewRides();
                    case 3 -> {
                        ds.viewRides();
                        System.out.print("Enter Ride ID to update: ");
                        int id = readInt(sc);
                        System.out.print("New Source: "); String ns = sc.nextLine().trim();
                        System.out.print("New Destination: "); String nd = sc.nextLine().trim();
                        System.out.print("New Date (YYYY-MM-DD): "); String ndt = sc.nextLine().trim();
                        System.out.print("New Time (HH:MM): "); String nt = sc.nextLine().trim();
                        System.out.print("New Seats: "); int ns1 = readInt(sc);
                        System.out.print("New Fare per seat: "); double nf = readDouble(sc);
                        ds.updateRide(id, ns, nd, ndt, nt, ns1, nf);
                    }
                    case 4 -> {
                        ds.viewRides();
                        System.out.print("Enter Ride ID to delete: ");
                        int id = readInt(sc);
                        ds.deleteRide(id);
                    }
                    case 5 -> {
                        ds.getRides().forEach(r -> {
                            System.out.println(r);
                            if (r.getBookings().isEmpty()) {
                                System.out.println("No bookings yet for this ride.");
                            } else {
                                System.out.println("Bookings:");
                                r.getBookings().forEach(b -> System.out.println("➡ " + b.summary()));
                            }
                            System.out.println();
                        });
                    }
                    case 6 -> { return; }
                    default -> System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("❌ " + e.getMessage());
            }
        }
    }

    private static void riderMenu(Scanner sc, DriverService ds, RiderService rs) {
        while (true) {
            System.out.println("\n--- Rider Menu ---");
            System.out.println("1. View All Available Rides");
            System.out.println("2. Search Ride by Location");
            System.out.println("3. Book a Ride");
            System.out.println("4. View Booking History");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");
            int choice = readInt(sc);

            switch (choice) {
                case 1 -> ds.viewRides();
                case 2 -> {
                    System.out.print("Enter Source: ");
                    String src = sc.nextLine().trim();
                    System.out.print("Enter Destination: ");
                    String dest = sc.nextLine().trim();
                    rs.searchRides(ds.getRides(), src, dest);
                }
                case 3 -> {
                    ds.viewRides();
                    System.out.print("Enter Ride ID to book: ");
                    int id = readInt(sc);
                    Ride ride = ds.findRideById(id);
                    if (ride == null) {
                        System.out.println("❌ Invalid Ride ID!");
                        break;
                    }
                    System.out.print("Enter Rider Name: ");
                    String riderName = sc.nextLine().trim();
                    System.out.print("Enter number of seats to book: ");
                    int seats = readInt(sc);
                    if (seats <= 0) {
                        System.out.println("❌ Invalid seat count. Must be positive.");
                        break;
                    }
                    rs.bookRide(riderName, ride, seats, ride.getFare());
                }
                case 4 -> rs.viewBookings();
                case 5 -> { return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }


    private static int readInt(Scanner sc) {
        while (true) {
            try {
                int val = Integer.parseInt(sc.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }

    private static double readDouble(Scanner sc) {
        while (true) {
            try {
                double val = Double.parseDouble(sc.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
