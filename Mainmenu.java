package moviemanagement;

import java.util.Scanner;

public class Mainmenu {

    public static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Pass scanner to Login
        Login login = new Login(sc);

        if (!login.authenticate()) {
            System.out.println("Login Failed!");
            return;
        }

        Booking booking = new Booking();

        while (true) {
            System.out.println("\n----- Main Menu -----");
            System.out.println("1. View Movies");
            System.out.println("2. Book Tickets");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input!");
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine(); // consume leftover newline ✔ IMPORTANT FIX

            switch (choice) {
                case 1:
                    MovieList.displayMovies();
                    break;

                case 2:
                    booking.startBooking();
                    break;

                case 3:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

