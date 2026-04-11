package in.hb.hotel;

import java.io.*;
import java.util.*;


class Room {
    int roomId;
    String category;
    double price;
    boolean isAvailable;

    public Room(int roomId, String category, double price) {
        this.roomId = roomId;
        this.category = category;
        this.price = price;
        this.isAvailable = true;
    }

    public String toString() {
        return "Room ID: " + roomId + " | " + category + " | ₹" + price + 
               " | " + (isAvailable ? "Available" : "Booked");
    }
}


class Booking {
    String customerName;
    int roomId;
    String category;
    double amountPaid;

    public Booking(String name, int roomId, String category, double amountPaid) {
        this.customerName = name;
        this.roomId = roomId;
        this.category = category;
        this.amountPaid = amountPaid;
    }

    public String toString() {
        return customerName + "," + roomId + "," + category + "," + amountPaid;
    }
}


class HotelSystem {
    List<Room> rooms = new ArrayList<>();
    List<Booking> bookings = new ArrayList<>();

    public HotelSystem() {
        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Standard", 2000));
        rooms.add(new Room(201, "Deluxe", 4000));
        rooms.add(new Room(202, "Deluxe", 4000));
        rooms.add(new Room(301, "Suite", 7000));
    }


    public void searchRooms(String category) {
        System.out.println("\nAvailable " + category + " Rooms:");
        for (Room r : rooms) {
            if (r.category.equalsIgnoreCase(category) && r.isAvailable) {
                System.out.println(r);
            }
        }
    }


    public void bookRoom(String name, int roomId) {
        for (Room r : rooms) {
            if (r.roomId == roomId && r.isAvailable) {
                r.isAvailable = false;

                System.out.println("Processing payment...");
                System.out.println("Payment Successful!");

                Booking b = new Booking(name, r.roomId, r.category, r.price);
                bookings.add(b);

                saveToFile(b);

                System.out.println("Booking Confirmed!");
                return;
            }
        }
        System.out.println("Room not available!");
    }


    public void cancelBooking(int roomId) {
        Iterator<Booking> it = bookings.iterator();

        while (it.hasNext()) {
            Booking b = it.next();
            if (b.roomId == roomId) {
                it.remove();

                for (Room r : rooms) {
                    if (r.roomId == roomId) {
                        r.isAvailable = true;
                    }
                }

                System.out.println("Booking Cancelled!");
                return;
            }
        }
        System.out.println("Booking not found!");
    }

    public void viewBookings() {
        System.out.println("\n--- Booking Details ---");
        for (Booking b : bookings) {
            System.out.println("Name: " + b.customerName +
                               " | Room: " + b.roomId +
                               " | Category: " + b.category +
                               " | Paid: ₹" + b.amountPaid);
        }
    }

    public void saveToFile(Booking b) {
        try (FileWriter fw = new FileWriter("bookings.txt", true)) {
            fw.write(b.toString() + "\n");
        } catch (IOException e) {
            System.out.println("Error saving booking!");
        }
    }
}

public class HotelReservationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HotelSystem system = new HotelSystem();

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Category (Standard/Deluxe/Suite): ");
                    String cat = sc.next();
                    system.searchRooms(cat);
                    break;

                case 2:
                    sc.nextLine(); 
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Room ID: ");
                    int roomId = sc.nextInt();
                    system.bookRoom(name, roomId);
                    break;

                case 3:
                    System.out.print("Enter Room ID to cancel: ");
                    int cancelId = sc.nextInt();
                    system.cancelBooking(cancelId);
                    break;

                case 4:
                    system.viewBookings();
                    break;

                case 0:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}