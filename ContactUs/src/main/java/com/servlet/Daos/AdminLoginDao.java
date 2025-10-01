package com.servlet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminLoginDao {
	String queryString = "select * from admin_table where email=? and password=?";
	String url = "jdbc:mysql://localhost:3306/jdbc";
	String username = "root";
	String dbPassword = "";
	
	public boolean check(String email, String password) {
		
		try {
			System.out.println(email);
			System.out.println(password);
			Class.forName("com.mysql.jdbc.Driver");
			Connection conn = DriverManager.getConnection(url, username, dbPassword);
			PreparedStatement st = conn.prepareStatement(queryString);
			st.setString(1, email);
			st.setString(2, password);
			
			ResultSet rs = st.executeQuery();
			if(rs.next()) {
				return true;
			}
			
			return false;
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return false;
	}
}
