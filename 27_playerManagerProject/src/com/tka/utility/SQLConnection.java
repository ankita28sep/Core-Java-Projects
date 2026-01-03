package com.tka.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SQLConnection {
	static String path = "com.mysql.cj.jdbc.Driver";
	static String url = "jdbc:mysql://localhost:3306/practice";
	static String uname = "root";
	static String pass = "root";
// Estabilish connection
	public static Connection getConnection() {
		Connection conn = null;
		try {
			Class.forName(path);
			conn = DriverManager.getConnection(url, uname, pass);

		} catch (ClassNotFoundException e) {

			e.printStackTrace();
		} catch (SQLException e) {

			e.printStackTrace();
		}
		return conn;
	}
//close connections
	public static void closeConnection(Connection conn, PreparedStatement pstmt) {
		if (conn != null && pstmt != null) {
			try {
				pstmt.close();
				conn.close();
			} catch (SQLException e) {

				e.printStackTrace();
			}

		}
	}
//closing connections for prepared statement
	public static void closeConnection(Connection conn, Statement pstmt, ResultSet rs) {
		if (conn != null && pstmt != null) {
			try {
				pstmt.close();
				conn.close();
			} catch (SQLException e) {

				e.printStackTrace();
			}

		}
	}

}
