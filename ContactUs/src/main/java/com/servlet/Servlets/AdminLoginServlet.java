package com.servlet.Servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@SuppressWarnings("serial")
@WebServlet("/admin/login")
public class AdminLoginServlet extends HttpServlet {
		public void doGet(HttpServletRequest request, HttpServletResponse response) {
			String ctx = request.getContextPath();
			try {
				HttpSession session = request.getSession();
				if(session == null || session.getAttribute("email") == null) {
					response.sendRedirect(ctx + "/login.jsp");
				} else {
					//send to the request
					response.sendRedirect(ctx + "/admin/contactus/requests");
				}
				
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
    }

