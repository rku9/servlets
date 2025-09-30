<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<!-- include tag to import some other files we need -->    
<%@ include file="../java/com/servlet/AddServlet.java"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<!-- we can write all of the logic in the add servlet in here.
	 and give it a style.
	 The request, printwriter etc objects are created by the server itself.
 -->
<body style="background-color: grey">
	<%! 
	String s = "krkfrkjfhrj"; 
	%> 
	<h1>This is the heading.</h1>
	<%
		int i = Integer.parseInt(request.getParameter("num1"));
	 	int j = Integer.parseInt(request.getParameter("num2"));	
		out.println("Output of the operation is: "+(i+j) + "<br>");
		
		out.println(s + "<br>");
	%> 
	
	<%= "The string is: " + s + "<br>" %>
	
</body>
</html>