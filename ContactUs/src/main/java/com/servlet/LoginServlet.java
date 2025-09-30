package com.servlet;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet {
	public void doPost(HttpServletRequest request, HttpServletResponse response) {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        String queryStatusMessage = "";
        
        try {
        	AdminLoginDao adminLoginDao = new AdminLoginDao();
        	if (adminLoginDao.check(email, password)) {
        		System.out.println("kvhfjdfkjndskfjjn");
        		HttpSession session = request.getSession();
        		session.setAttribute("email", email);
        	} else {
        		System.out.println("qwpoeir");
        		response.sendRedirect("login.jsp");
        	};
        } catch (IOException e) {
            e.printStackTrace();
        }

        //now set the msg att and dispatch it to the form.jsp
//        request.setAttribute("queryStatusMessage", queryStatusMessage);
//        RequestDispatcher rd = request.getRequestDispatcher("contactus.jsp");
//        try {
//            rd.forward(request, response);
//        } catch (ServletException | IOException e) {
//            e.printStackTrace();
//        }
    }
}
