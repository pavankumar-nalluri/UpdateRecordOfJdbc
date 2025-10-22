package Update;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class updateSingleRecordWithEndUserInput {

	static final String Driver_Name = "com.mysql.cj.jdbc.Driver";
	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs30_32";
	static final String username = "root";
	static final String password = "admin";

	public static void main(String[] args) {
		try (Connection con = DriverManager.getConnection(jdbc_url, username, password);
				Statement st = con.createStatement()) {
			String sql = "UPDATE EMPLOYEE SET ESAL=100000 WHERE Eid=103";
			int rows = st.executeUpdate(sql);
			System.out.println(rows + " : record is updated successfully");
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

}
