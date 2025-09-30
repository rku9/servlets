package com.login;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@SuppressWarnings({"serial"})
@WebServlet("/login")
public class LoginServlet extends HttpServlet{
	public void doPost(HttpServletRequest request, 
			HttpServletResponse response) {
		String userName = request.getParameter("username");
		String passWordString = request.getParameter("password");
//		Here we have to check for the session. Only then print "Welcome".
//		Else show the login page.
		if(userName.equals("rajat") && 
				passWordString.equals("is pretty cool")) {
			//check for the session and only redirect it to the 
			//welcome if the session is appropriate.
			HttpSession session = request.getSession();
			session.setAttribute("username", userName);
			//we have to send the user to the welcome page
			//but before that we need to set the name attribute,
			//so that we can use it for dynamic requests.
//			request.setAttribute("username", userName);
			try {
				response.sendRedirect("welcome.jsp");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}		
		} 
		//if we comment this out and the name and password are false then
		//the url after hitting this servlet prints nothing as the life cycle
		//of the response object is done and nothing is buffered into the writer.
		
		else {
			try {
				response.sendRedirect("login.jsp");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
