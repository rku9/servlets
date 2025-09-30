package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
public class ContextConfigServlet extends HttpServlet{
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
		PrintWriter out = response.getWriter();
		
		out.print("Hi ");
		
		//context is global.
//		ServletContext context = request.getServletContext();
//		String contextStr = context.getInitParameter("name");
//		out.println(contextStr);
		
		//config is confined to the servlet.
		ServletConfig config = getServletConfig();
		String configString = config.getInitParameter("name");
		out.println(configString);
	}
}
