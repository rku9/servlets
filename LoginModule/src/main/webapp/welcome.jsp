<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
		if(session.getAttribute("username")==null){
			response.sendRedirect("login.jsp");
		}
	%>
	Welcome ${username}.
	<a href="videos.jsp">Click here for the link of the videos. You need to be logged in.</a>
	<!-- 
		as always the / in the html pages append the path to the root and not the context.
		use "path.jsp" etc.
	 -->
	 <form action="logout">
	 	<button type="submit" >Log out</button>
	 </form>
	 
</body>
</html>