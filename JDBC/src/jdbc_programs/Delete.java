package jdbc_programs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class Delete {

	public static void main(String[] args) throws SQLException {
		String url = "jdbc:mysql://localhost:3306/lokesh1";
		String user = "root";
		String pass = "Lokesh@882";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection(url,user,pass);
			String q = "delete from student where id = ?";
			PreparedStatement stmt = conn.prepareStatement(q);
			stmt.setInt(1, 7);
			System.out.println(stmt.executeUpdate()+" Rows Affected ");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
