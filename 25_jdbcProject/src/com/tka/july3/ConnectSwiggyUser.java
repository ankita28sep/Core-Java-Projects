package com.tka.july3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectSwiggyUser {

	public static void main(String[] args) {
		Connection conn=null;
		Statement st=null;
		ResultSet rs= null;
		String path = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/batch1255db";
		String uname = "root";
		String password = "root";
		String querry1 = "SELECT *FROM swiggy_user";

		// Step 1 : Load driver class
		try {
			Class.forName(path);
			System.out.println("Class loaded successfully");
			// Step 2: Establish connection
			conn = DriverManager.getConnection(url, uname, password);
			System.out.println("connection estabilished successfully");
			// Step 3: statement creation
			st = conn.createStatement();
			System.out.println("statement created successfully");

			// Step 4 execute query
			rs = st.executeQuery(querry1);

			while (rs.next()) {
				int uid = rs.getInt(1);
				String name = rs.getString(2);
				String email = rs.getString(3);
				// Step 6 process result set
				SwiggyUser sw = new SwiggyUser(uid, name, email);
				System.out.println(
						"User id : " + sw.getUid() + " User Name: " + sw.getUname() + " Email: " + sw.getEmail());
			}
		} catch (ClassNotFoundException e) {
			System.out.println("NO such class found " + " ' " + path + " '' ");
		} catch (SQLException e) {
			e.printStackTrace();

		}finally {
			try {
			if(conn!=null&&st!=null&&rs!=null) {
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


