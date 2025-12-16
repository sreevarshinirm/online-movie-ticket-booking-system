package moviemanagement;
import java.sql.*;

public class MovieList {

    public static void displayMovies() {
        try {
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/sree",
                    "root",
                    "root"
            );

            String query = "SELECT * FROM movies";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("\n----- Available Movies -----");

            int index = 1;  // <-- Add a counter

            while (rs.next()) {
                System.out.println(
                    index + ". " +                                          // <-- print index instead of movie_id
                    rs.getString("title") + " | " +
                    rs.getString("genre") + " | " +
                    rs.getInt("duration_minutes") + " mins | ₹" +
                    rs.getDouble("ticket_price")
                );
                index++;   // <-- Increase counter
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
