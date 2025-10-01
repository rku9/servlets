package com.servlet.Daos;

import java.sql.Statement;
import java.time.LocalDateTime;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.servlet.Models.Query;

public class QueryRequestDao {
	private final String url = "jdbc:mysql://localhost:3306/jdbc";
    private final String user = "root";
    private final String password = "";
    
	public List<Query> getQueries(){
		List<Query> queries = new ArrayList<>();
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection conn = DriverManager.getConnection(url, user, password);
			Statement st = conn.createStatement();
			String sqlQuery = "select * from query";
			ResultSet rs = st.executeQuery(sqlQuery);
			while(rs.next()) {
				int id = rs.getInt(1);
				String name = rs.getString(2);
				String email = rs.getString(3);
				String message = rs.getString(4);
				Boolean isArchived = rs.getBoolean(5);
				LocalDateTime localDateTime = rs.getObject(6, LocalDateTime.class);
				
//				System.out.println(id);
				Query query = new Query(id, name, email, message, isArchived, localDateTime);
				queries.add(query);
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		System.out.println("queries size: "+queries.size());
		return queries;
	}
}
