package com.servlet.Daos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminLoginDao {
	String sqlQuery = "select * from admin_table where email=? and password=?";
	String url = "jdbc:mysql://localhost:3306/jdbc";
	String user = "root";
	String dbPassword = "";
	
	public boolean check(String email, String password) {
		
		try {
			System.out.println(email);
			System.out.println(password);
			Class.forName("com.mysql.jdbc.Driver");
			Connection conn = DriverManager.getConnection(url, user, dbPassword);
			PreparedStatement ps = conn.prepareStatement(sqlQuery);
			ps.setString(1, email);
			ps.setString(2, password);
			
			ResultSet rs = ps.executeQuery();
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
