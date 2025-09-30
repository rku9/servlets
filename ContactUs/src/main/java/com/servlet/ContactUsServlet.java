package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

@WebServlet("/contactus")
public class ContactUsServlet extends HttpServlet {
	String url = "jdbc:mysql://localhost:3306/jdbc";
		String user = "root";
		String password = "";
    public void doPost(HttpServletRequest request, HttpServletResponse response) {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String message = request.getParameter("message");
        
        try {
        	Class.forName("com.mysql.jdbc.Driver");
        } catch (Exception e) {
			// TODO: handle exception
		}
        String queryStatusMessage = "";
        try(Connection conn = DriverManager.getConnection(url, user, password)) {
        	
            String query = "INSERT INTO query(full_name, email, message) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, message);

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
        RequestDispatcher rd = request.getRequestDispatcher("contactus.jsp");
        try {
            rd.forward(request, response);
        } catch (ServletException | IOException e) {
            e.printStackTrace();
        }
    }
}
