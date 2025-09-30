<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body bgcolor="red">
Error from the error.jsp file.
	<%
		//here we can define how the error page would like.
		//here we can use the implicitly created exception object.
		//but we have to get it first.
		//we have to mention where the error might happen to call this page.
		//to use the exceptio object we have set the isErrorPage to true in the 
		//directive tag.
	%>
	<%= exception.getMessage() %>
</body>
</html>
<!--  
//try {
		//int x = 9/0;
		//} catch (Exception e) {
			//out.println("Error " + e.getMessage());
		//}
	//the above is fine in java code, but here we create
	//a separate page.
	//that page will be dedicated for the error.
	//here we have to first mention that the error page must
	//be printed if something bad happens.
	//done in the page tag. -->