package com.servlet.Daos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class QueryArchiveDao {
	private final String sqlQuery = "update query set isArchived = ? where id = ?";
	private final String url = "jdbc:mysql://localhost:3306/jdbc";
	private final String user = "root";
	private final String password = "";
	
	public void archive(int id, boolean toBeArchived) {
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection conn = DriverManager.getConnection(url, user, password);
			PreparedStatement ps = conn.prepareStatement(sqlQuery);
			ps.setBoolean(1, toBeArchived);
			ps.setInt(2, id);
			ps.executeUpdate();
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
	}
}
