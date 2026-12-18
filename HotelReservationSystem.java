
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String customerName = "";
        int roomNumber = 0;
        boolean booked = false;

        while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Book Room");
            System.out.println("2. View Booking");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    if (!booked) {
                        System.out.print("Enter customer name: ");
                        customerName = sc.nextLine();

                        System.out.print("Enter room number: ");
                        roomNumber = sc.nextInt();

                        booked = true;

                        System.out.println("Room booked successfully!");
                    } else {
                        System.out.println("Room is already booked!");
                    }
                    break;

                case 2:
                    if (booked) {
                        System.out.println("\nBooking Details");
                        System.out.println("Customer: " + customerName);
                        System.out.println("Room Number: " + roomNumber);
                    } else {
                        System.out.println("No booking found.");
                    }
                    break;

                case 3:
                    if (booked) {
                        booked = false;
                        customerName = "";
                        roomNumber = 0;

                        System.out.println("Booking cancelled successfully!");
                    } else {
                        System.out.println("No booking to cancel.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using our system!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
