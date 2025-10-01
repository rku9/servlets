package com.servlet.Servlets;

import java.io.IOException;
import java.util.List;

import com.servlet.Daos.QueryRequestDao;
import com.servlet.Models.Query;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/contactus/requests")
public class RequestServlet extends HttpServlet{
	//this servlet is responsible for fetching the data from the db,
	//creating the objects, building a list of obj, setting the attribute
	//and then passing it to the view.
	public void doGet(HttpServletRequest request, HttpServletResponse response) {
		QueryRequestDao queryRequestDao = new QueryRequestDao();
		List<Query> queries = queryRequestDao.getQueries();
		System.out.println("queries size: " + queries.size());
		request.setAttribute("queries", queries);
		RequestDispatcher dispatcher = request.getRequestDispatcher("/request.jsp");
		
		try {
			dispatcher.forward(request, response);
//			response.sendRedirect("/ContactUs/request.jsp");
		} catch (IOException | ServletException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
