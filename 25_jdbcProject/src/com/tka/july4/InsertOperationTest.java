package com.tka.july4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class InsertOperationTest {

	public static void main(String[] args) {

		String path = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/batch1255db";
		String uname = "root";
		String password = "root";
		Connection conn = null;
		PreparedStatement pstmt = null;
		String insertQuery = "INSERT INTO batch1255db.player(jerceyNo,name,runs,wickets,tname)VALUES(? ,? ,? ,? ,?)";
		String deleteQuery = "DELETE FROM player WHERE jerceyNo=?";
		String updateQuerry = "UPDATE player SET tname=? WHERE  jerceyNo=?";
		// step 1: load driver class;
		try {
			Class.forName(path);
			System.out.println("class loaded");
			// step2 create connection
			conn = DriverManager.getConnection(url, uname, password);
			System.out.println("connection done");
			// step 3 create statement
			pstmt = conn.prepareStatement(deleteQuery);
			System.out.println("statement created");
		pstmt.setInt(1, 10);
			/* pstmt.setInt(1, 10);
			
			  pstmt.setString(2, "sachin Tendulkar"); 
			  pstmt.setInt(3, 10000);
			  pstmt.setInt(4, 200);
				pstmt.setString(5, "Retired MI");*/
			 
			System.out.println("here also  done");
			// step 4 execute querry
			int rowsAffected = pstmt.executeUpdate();
			if (rowsAffected != 0) {
				System.out.println(" operation successfull" + rowsAffected + " rows affected");
			} else {
				System.out.println("DELETE operation failed");
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			try {
				if (conn != null && pstmt != null) {
					pstmt.close();
					conn.close();
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
	}
}
