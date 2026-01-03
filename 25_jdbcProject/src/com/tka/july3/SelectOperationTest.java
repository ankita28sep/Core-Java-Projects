package com.tka.july3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectOperationTest {

	public static void main(String[] args) {
		Connection conn = null;
		Statement st = null;
		ResultSet rs = null;
		String path = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/batch1255db";
		String uname = "root";
		String password = "root";
		String qurrey1 = "SELECT * FROM player";
		try {
			// Step 1 load the driver class
			Class.forName(path);
			System.out.println("driver class loaded successfully");
			// step 2 create a connection
			conn = DriverManager.getConnection(url, uname, password);
			System.out.println("connection estabilished successfully");
			// step 3 create a statement

			st = conn.createStatement();
			System.out.println("Statement created successfully");
			// step 4 execute statement
			rs = st.executeQuery(qurrey1);
			while (rs.next()) {
				int jn = rs.getInt(1);
				String name = rs.getString(2);
				int runs = rs.getInt(3);
				String wickets = rs.getString(4);
				String tname = rs.getString(5);
				// step 5 process the result set
				System.out.println(
						"jn= " + jn + " name= " + name + " runs= " + runs + " wk= " + wickets + " tname= " + tname);
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		} // Step 6 close the connection
		finally {
			try {
				if (conn != null && st != null && rs != null) {
					rs.close();
					st.close();
					conn.close();
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
