import java.util.Scanner;

class Reservation {
    String customerName;
    int roomNumber;

    Reservation(String customerName, int roomNumber) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
    }

    void displayDetails() {
        System.out.println("\n--- Reservation Details ---");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Room Number: " + roomNumber);
    }
}

public class HotelReservationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Hotel Reservation System =====");

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();

        Reservation reservation = new Reservation(name, roomNo);

        System.out.println("\nRoom booked successfully!");
        reservation.displayDetails();

        sc.close();
    }
}