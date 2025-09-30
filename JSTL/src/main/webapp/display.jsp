<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
Hello
	<!-- the request is received here from the servlet -->
	<%
		String name = (String) request.getAttribute("name");
		out.println(" " + name);
	%>
	
	Hello ${name}
</body>
</html>