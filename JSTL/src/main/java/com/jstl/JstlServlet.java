package com.jstl;

import java.io.IOException;
import java.net.http.HttpClient;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@SuppressWarnings({"serial", "unused"})
@WebServlet("/jstl")
public class JstlServlet extends HttpServlet{
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//set some attribute here and then pass the request to the appropriate servlet or jsp file.
		String name = "abc";
		request.setAttribute("name", name);
		RequestDispatcher dispatcher = request.getRequestDispatcher("display.jsp");
		dispatcher.forward(request, response);
	}
}
