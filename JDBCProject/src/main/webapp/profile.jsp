<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
 	101<br>
 	Rajat<br>
 	89<br>
 	<%
 		String url = "jdbc:mysql://localhost:3306/jdbc";
 		String user = "root";
 		String password = "";
 		Class.forName("com.mysql.jdbc.Driver");
 		Connection conn = DriverManager.getConnection(url, user, password);
 		Statement st = conn.createStatement();
 		String query = "select * from user;";
 		ResultSet rs = st.executeQuery(query);
 		while(rs.next()){
 			out.println(rs.getString(1));
 			out.println(rs.getString(2));
 			out.println(rs.getString(3) + "<br>");
 		}
 	%>
</body>
</html>