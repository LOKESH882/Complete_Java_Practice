package jdbc_programs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Read {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/lokesh1";
		String user = "root";
		String pass = "Lokesh@882";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection(url,user,pass);
			String q = "Select * from student";
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(q);
			
			while(rs.next()) {
				System.out.println("ID->"+rs.getInt(1));
				System.out.println("AGE->"+rs.getInt(2));
				System.out.println("CITY->"+rs.getString(3));
				System.out.println("NAME->"+rs.getString(4));
				System.out.println("===========================");
				}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}

}
