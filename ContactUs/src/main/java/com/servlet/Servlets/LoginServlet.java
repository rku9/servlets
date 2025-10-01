package com.servlet.Servlets;

import java.io.IOException;

import com.servlet.Daos.AdminLoginDao;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{
	public void doPost(HttpServletRequest request, HttpServletResponse response) {
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String ctx = request.getContextPath();
        String queryStatusMessage = "";
        
        try {
        	AdminLoginDao adminLoginDao = new AdminLoginDao();
        	if (adminLoginDao.check(email, password)) {
//        		System.out.println("kvhfjdfkjndskfjjn");
        		HttpSession session = request.getSession();
        		session.setAttribute("email", email);
        		response.sendRedirect(ctx + "/admin/contactus/requests");
        	} else {
//        		System.out.println("qwpoeir");
        		response.sendRedirect(ctx + "/ContactUs/login.jsp");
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
