package com.tka.miniproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateBackup {

	public static void main(String[] args) {
		String path = "com.mysql.cj.jdbc.Driver";
		Connection conn = null;
		Statement st = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		String url = "jdbc:mysql://localhost:3306/batch1255db";
		String uname = "root";
		String password = "root";
		String selectQuery = "SELECT * FROM student";
		String createTable = "CREATE TABLE batch1255db.backup1( roll INT ,name varchar(20),marks INT)";
		String insertQuery = "INSERT INTO batch1255db.backup (roll,name,marks) VALUES( ? ,? ,? )";
		try {
			Class.forName(path);
			System.out.println("class loaded");
			conn = DriverManager.getConnection(url, uname, password);
			System.out.println("connection done");
			// creating backup table
			st = conn.createStatement();
			System.out.println("statement created");
			// rs = st.executeQuery(createTable);
			int kelaKaNahiMelya= st.executeUpdate(createTable);
		
			// Fetching records from student
			rs = st.executeQuery(selectQuery);

			pstmt = conn.prepareStatement(insertQuery);
			int affected=0;
			while (rs.next()) {
				int r = rs.getInt(1);
				String n = rs.getString(2);
				int m = rs.getInt(3);
				pstmt.setInt(1, r);
				pstmt.setString(2, n);
				pstmt.setInt(3, m);	
			affected = pstmt.executeUpdate();
			affected++;
			}
			if (affected > 0) {
				System.out.println("values inserted sucessfully");
			} else {
				System.out.println("INSERT operation failed");
			}
			System.out.println( affected + " rows Affected");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			if(conn!=null&&rs!=null&&st!=null&&pstmt!=null) {
				try {
					rs.close();
					pstmt.close();
					st.close();
					conn.close();
				} catch (SQLException e) {
					
					e.printStackTrace();
				}
				
			}
		}

	}

}
