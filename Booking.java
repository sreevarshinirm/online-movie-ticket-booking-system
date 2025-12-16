package moviemanagement;

import java.sql.*;

public class Booking {

    public Booking() {}

    public void startBooking() {
        System.out.print("Enter Show ID: ");
        int showId = Mainmenu.sc.nextInt();
        Mainmenu.sc.nextLine(); // clear buffer

        displaySeats(showId);

        System.out.print("Select Seat Number (e.g., A3): ");
        String seatNumber = Mainmenu.sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String customerName = Mainmenu.sc.nextLine();

        System.out.print("Enter Customer Phone: ");
        String customerPhone = Mainmenu.sc.nextLine();

        bookSeat(showId, seatNumber, customerName, customerPhone);
    }

    // ---------------- DISPLAY AVAILABLE SEATS ----------------
    public void displaySeats(int showId) {
        try {
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/sree",
                    "root",
                    "root"
            );

            String query = "SELECT seat_number FROM seats WHERE show_id = ? AND is_booked = 0";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, showId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n---- Available Seats ----");
            while (rs.next()) {
                System.out.print(rs.getString("seat_number") + " ");
            }
            System.out.println();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- BOOK SEAT ----------------
    public void bookSeat(int showId, String seatNumber, String customerName, String customerPhone) {
        try (Connection conn = DBConnection.getConnection()) {

            // 1. CHECK IF SEAT EXISTS & STATUS
            String checkQuery = "SELECT is_booked FROM seats WHERE show_id = ? AND seat_number = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setInt(1, showId);
            checkStmt.setString(2, seatNumber);

            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                System.out.println("Seat does not exist!");
                return;
            }

            if (rs.getInt("is_booked") == 1) {
                System.out.println("Seat already booked!");
                return;
            }

            // 2. UPDATE is_booked = 1
            String updateQuery = "UPDATE seats SET is_booked = 1 WHERE show_id = ? AND seat_number = ?";
            PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
            updateStmt.setInt(1, showId);
            updateStmt.setString(2, seatNumber);
            updateStmt.executeUpdate();

            // 3. INSERT booking record
            String insertBooking =
            	    "INSERT INTO bookings (show_id, seat_number, customer_name) VALUES (?, ?, ?)";


            PreparedStatement insertStmt = conn.prepareStatement(insertBooking);
            insertStmt.setInt(1, showId);
            insertStmt.setString(2, seatNumber);
            insertStmt.setString(3, customerName);

            insertStmt.executeUpdate();

            System.out.println("\nSeat booked successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

