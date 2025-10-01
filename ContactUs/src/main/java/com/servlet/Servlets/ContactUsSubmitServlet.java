package com.servlet.Servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/contactus/submit")
public class ContactUsSubmitServlet extends HttpServlet{
	String url = "jdbc:mysql://localhost:3306/jdbc";
	String user = "root";
	String password = "";
	
	@Override
	public void doPost(HttpServletRequest request, HttpServletResponse response) {
    String name = request.getParameter("name");
    String email = request.getParameter("email");
    String message = request.getParameter("message");
    boolean isArchived = false;
    LocalDateTime createdAt = LocalDateTime.now();
    
    try {
    	Class.forName("com.mysql.jdbc.Driver");
    } catch (Exception e) {
		// TODO: handle exception
	}
    String queryStatusMessage = "";
    try(Connection conn = DriverManager.getConnection(url, user, password)) {
    	
        String query = "INSERT INTO query(full_name, email, message, isArchived, createdAt) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, name);
        ps.setString(2, email);
        ps.setString(3, message);
        ps.setBoolean(4,  isArchived);
        ps.setObject(5, createdAt);

        int newRowsAdded = ps.executeUpdate();

        if(newRowsAdded > 0) {
                queryStatusMessage = "Data submitted successfully!";
            } else {
                queryStatusMessage = "Something went wrong!";
            }
            //System.out.println("Query has been noted down. Please give us minimum of 24 hours to get the resolution.");
    } catch (SQLException e) {
        throw new RuntimeException(e);
    }

    //now set the msg att and dispatch it to the form.jsp
    request.setAttribute("queryStatusMessage", queryStatusMessage);
    RequestDispatcher rd = request.getRequestDispatcher("/contactus.jsp");
    try {
        rd.forward(request, response);
    } catch (ServletException | IOException e) {
        e.printStackTrace();
    }
}
}
