package com.servlet.Servlets;

import java.io.IOException;

import com.servlet.Daos.QueryArchiveDao;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/admin/archive")
public class ArchiveServlet extends HttpServlet{
	public void service(HttpServletRequest request, HttpServletResponse response) {
		String ctx = request.getContextPath();
		//we receive the id of the query archived here.
		int archivedQueryId = Integer.parseInt(request.getParameter("queryId"));
		boolean toBeArchived = Boolean.parseBoolean(request.getParameter("toBeArchived"));
		//talk to the db and set the isArch att false.
		
		QueryArchiveDao queryArchiveDao = new QueryArchiveDao();
		queryArchiveDao.archive(archivedQueryId, toBeArchived);
		
		try {
			response.sendRedirect(ctx + "/admin/contactus/requests");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
