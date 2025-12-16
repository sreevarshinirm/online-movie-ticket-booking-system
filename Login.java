package moviemanagement;

import java.sql.*;

public class Login {

    public static java.util.Scanner sc;

    public Login(java.util.Scanner mainScanner) {
        sc = mainScanner;   // Use Mainmenu’s scanner
    }

    public boolean authenticate() {

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return true;  // Login success
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false; // Login fail
    }
}
