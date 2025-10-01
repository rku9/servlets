package com.servlet.Servlets;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet{
	public void service(HttpServletRequest request, HttpServletResponse response) {
		String ctx = request.getContextPath();
		HttpSession session = request.getSession();
		session.setAttribute("email", null);
		
		String logoutConfirmation = "You have been successfully logged out.";
		session.setAttribute("logoutConfirmation", logoutConfirmation);
		try {
			response.sendRedirect(ctx + "/admin/login");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
