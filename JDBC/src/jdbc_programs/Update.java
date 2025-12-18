package jdbc_programs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Update {

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/lokesh1","root","Lokesh@882");
			String q= "update student set age = ? where id = ?";
			PreparedStatement stmt = conn.prepareStatement(q);
			stmt.setInt(1, 22);
			stmt.setInt(2, 4);
			int rs = stmt.executeUpdate();
			
			System.out.println(rs+" Update Successfully");
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
