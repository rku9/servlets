package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.http.HttpRequest;
import java.util.Arrays;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings({ "unused", "serial" })
@WebServlet("/square")
public class SquareServlet extends HttpServlet{
	
	public void doGet(HttpServletRequest request, 
			HttpServletResponse response) {
		
		//the following print writer is tied to the response obj.
		//the latter holds a strong ref to the object and this needs
		//to be gc'd for the writer to close.
		
		//way to pass the params from the add servlet.
	
//		int i = Integer.parseInt(request.getParameter("num1"));
//		int j = Integer.parseInt(request.getParameter("num2"));
		
//		int k = Integer.parseInt(request.getParameter("k"));
		
//		int k = (int) request.getAttribute("k");

		
		
		//httpSession
		
//		HttpSession session = request.getSession();
//		//extract the value k from the request session.
//		int k = (int) session.getAttribute("k");
//		
//		// using some calculation in the add servlet and then passing
//		
//		try {
//		PrintWriter out = response.getWriter();
////		out.println("final result: "+Math.pow(i+j, 2));
//		out.println("final result: " + Math.pow(k,  2));
//	} catch (IOException e) {
//		// TODO Auto-generated catch block
//		e.printStackTrace();
//	}
		
		//using the cookie.
		 Cookie[] cookies = request.getCookies();
		 int k = 0;
		 for(var cookie: cookies) {
			 if(cookie.getName().equals("k")) {
				 k = Integer.parseInt(cookie.getValue()); 
			 }
		 }
		 
		 try {
			 PrintWriter out = response.getWriter();
			 out.println("final result: "+k*k);
		 } catch(IOException e) {
			 e.printStackTrace();
		 }
	}
}
