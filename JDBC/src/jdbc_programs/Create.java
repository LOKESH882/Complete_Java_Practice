package jdbc_programs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Create {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/lokesh1";
        String user = "root";
        String pass = "Lokesh@882";
        Scanner sc = new Scanner(System.in);
        PreparedStatement stmt = null;

        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url, user, pass);
            System.out.println("Connected to Database...");
                        String q = "INSERT INTO student VALUES (?, ?, ?, ?)";
                        stmt = conn.prepareStatement(q);
                        stmt.setInt(1, 7);
                        stmt.setInt(2, 22);
                        stmt.setString(3, "abcd");
                        stmt.setString(4, "efgh");

                        int rows = stmt.executeUpdate();
                        System.out.println(rows + " Row(s) inserted successfully.");
                        
            if (stmt != null)
                stmt.close();
            conn.close();
            sc.close();
            System.out.println("Database connection closed.");

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database error:");
            e.printStackTrace();
        }
    }
}
