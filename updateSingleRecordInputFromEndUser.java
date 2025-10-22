package Update;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class updateSingleRecordInputFromEndUser {
	static final String Driver_Name = "com.mysql.cj.jdbc.Driver";
	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs30_32";
	static final String username = "root";
	static final String password = "admin";

	public static void main(String[] args) {
		try (Connection con = DriverManager.getConnection(jdbc_url, username, password);
				Scanner sc = new Scanner(System.in);) {
			System.out.println("enter the EID to update");
			int Eid = sc.nextInt();
			System.out.println("enter the new salary");
			int sal = sc.nextInt();

			String sql = "UPDATE EMPLOYEE SET Eid=? where Esal=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(103, 100000);
			ps.setInt(111, 200000);
			int rows = ps.executeUpdate();
			System.out.println(rows + "record update successfully");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}