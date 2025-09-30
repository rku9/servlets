package com.servlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.CookieHandler;
import java.net.http.HttpRequest;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings({ "unused", "serial" })
@WebServlet("/add")
public class AddServlet extends HttpServlet {
	
	//changing the name to doPost to make it clear that we want 
	//to work with the post method in the html file.
	//if the method in the html form is get then the servlet calls
	//calls the doGet and for the post it calls the doPost.
	//if we change the method to doPost then we need to specify the
	//method to post in the html forms.
	//we can change this in the inspect tab of the browser for that req.
	public void doGet(HttpServletRequest request, 
			 HttpServletResponse response) {
		 int i = Integer.parseInt(request.getParameter("num1"));
		 int j = Integer.parseInt(request.getParameter("num2"));
		 
//		 try {
//			 PrintWriter out = response.getWriter();
//			 out.println("final result: "+(i+j));
//		} catch (IOException e) { 
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		 
		 
		 //getting the final value and then passing that value to the other Servlet.
		 //after this the request won't carry the num1 and num2 but this value.
		 int k = i + j;
//		 request.setAttribute("k", k);
		  
		 //calling some other servlet from here.
		 //2 options: request dispatcher and redirect
//		 RequestDispatcher dispatcher = request.getRequestDispatcher("square");
//		 try {
//			dispatcher.forward(request, response); //this calls the service method of the target servlet.
//		} catch (ServletException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		 
		 //using the value and sendRedirect.
//		 try {
//			response.sendRedirect("square?k=" + k); //this involves writing to the http response stream.
//			//sets the status code to 302 and writes the location header.
//			//this header is sent over the network to the browser.
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		 //this is url rewriting.
		
		 //the above is one of the ways to transfer data from one servlet to another.
		 //1. session management
		 //2. cookies
		 //3. url rewriting.
		 
		 
		 //session management
//		 HttpSession session = request.getSession();
//		 session.setAttribute("k", k);
//		 try {
//			response.sendRedirect("square"); //this involves writing to the http response stream.
//			//sets the status code to 302 and writes the location header.
//			//this header is sent over the network to the browser.
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		 
		 //Cookies
		 Cookie cookie = new Cookie("k", k+"");
		 response.addCookie(cookie);
		 try {
			response.sendRedirect("square"); //this involves writing to the http response stream.
				//sets the status code to 302 and writes the location header.
				//this header is sent over the network to the browser.
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		 }
}
