package jdbc_programs;

import java.sql.*;
import java.util.Scanner;

public class MenuDriven {
    static String url = "jdbc:mysql://localhost:3306/lokesh1";
    static String user = "root";
    static String pass = "Lokesh@882";

    static Connection conn = null;
    static PreparedStatement prstmt = null;
    static Statement stmt = null;
    static ResultSet rs = null;

    public static void BoilerPlate() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver Loaded...");
            conn = DriverManager.getConnection(url, user, pass);
            System.out.println("Connection Created...");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    public static void Read() {
        try {
            stmt = conn.createStatement();
            String q = "SELECT * FROM student";
            rs = stmt.executeQuery(q);

            while (rs.next()) {
                System.out.println("-----------------------------");
                System.out.println("ID -> " + rs.getInt("id"));
                System.out.println("AGE -> " + rs.getInt("age"));
                System.out.println("NAME -> " + rs.getString("name"));
                System.out.println("CITY -> " + rs.getString("city"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void Insert() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            System.out.print("Enter AGE: ");
            int age = sc.nextInt();
            System.out.print("Enter NAME: ");
            String name = sc.next();
            System.out.print("Enter CITY: ");
            String city = sc.next();

            String q = "INSERT INTO student (id, age, name, city) VALUES (?, ?, ?, ?)";
            prstmt = conn.prepareStatement(q);
            prstmt.setInt(1, id);
            prstmt.setInt(2, age);
            prstmt.setString(3, name);
            prstmt.setString(4, city);

            int rows = prstmt.executeUpdate();
            System.out.println(rows + " Row(s) Inserted Successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void Update() {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("What column do you want to update (age/name/city)? ");
            String column = sc.next();

            System.out.print("Enter ID of record to update: ");
            int id = sc.nextInt();

            System.out.print("Enter new value: ");
            String newValue = sc.next();

            String q = "UPDATE student SET " + column + " = ? WHERE id = ?";
            prstmt = conn.prepareStatement(q);

            // All columns are stored as String for simplicity
            prstmt.setString(1, newValue);
            prstmt.setInt(2, id);

            int rows = prstmt.executeUpdate();
            System.out.println(rows + " Row(s) Updated Successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void Delete() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter ID to delete: ");
            int id = sc.nextInt();

            String q = "DELETE FROM student WHERE id = ?";
            prstmt = conn.prepareStatement(q);
            prstmt.setInt(1, id);

            int rows = prstmt.executeUpdate();
            System.out.println(rows + " Row(s) Deleted Successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int option;

        BoilerPlate();

        do {
            System.out.println("\nSelect Option...");
            System.out.println("1. Insert");
            System.out.println("2. Read");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Exit");

            option = sc.nextInt();

            switch (option) {
                case 1 -> Insert();
                case 2 -> Read();
                case 3 -> Update();
                case 4 -> Delete();
                case 5 -> {
                    System.out.println("Closing connections and exiting...");
                    try {
                        if (conn != null) conn.close();
                        if (stmt != null) stmt.close();
                        if (prstmt != null) prstmt.close();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
                default -> System.out.println("Invalid Choice, try again!");
            }
        } while (option != 5);
    }
}
