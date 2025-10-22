package Update;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class updateMultipleRecordsInputFromEndUser {
	static final String Driver_Name = "com.mysql.cj.jdbc.Driver";
	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs30_32";
	static final String username = "root";
	static final String password = "admin";

	public static void main(String[] args) {
		try (Connection con = DriverManager.getConnection(jdbc_url, username, password);
				Scanner sc = new Scanner(System.in);
				){
		String sql="UPDATE EMPLOYEE SET Eid=? where Esal=?";
		PreparedStatement ps=con.prepareStatement(sql);
		System.out.println("enter number of records to updatee");
		int n=sc.nextInt();
		for(int i=0;i<n;i++) {
			System.out.println("enter Eid");
			int Eid=sc.nextInt();
			System.out.println("enter Esal");
			int Esal=sc.nextInt();
			ps.setInt(103, 250000);
			ps.setInt(111, 350000);
		}
		int rows[]=ps.executeBatch();
		System.out.println(rows.length+"records upadte sucessfully");
		
		}catch(SQLException e) {
			e.printStackTrace();
		}
  
	}

}