<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Contact Us</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #fafafa;
            margin: 0;
            padding: 0;
        }
        .container {
            width: 400px;
            margin: 60px auto;
            padding: 20px;
            background: #fff;
            border: 1px solid #ddd;
            border-radius: 6px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        h1 {
            margin-top: 0;
            font-size: 24px;
            color: #333;
            text-align: center;
        }
        h5 {
            margin-bottom: 20px;
            text-align: center;
            color: #666;
            font-weight: normal;
        }
        label {
            display: block;
            margin: 8px 0 4px;
            color: #333;
        }
        input[type="email"],
        input[type="password"] {
            width: 100%;
            padding: 8px;
            border: 1px solid #ccc;
            border-radius: 4px;
            box-sizing: border-box;
        }
        input[type="submit"] {
            margin-top: 15px;
            width: 100%;
            padding: 10px;
            background-color: #4285f4;
            border: none;
            border-radius: 4px;
            color: white;
            font-size: 15px;
            cursor: pointer;
        }
        input[type="submit"]:hover {
            background-color: #357ae8;
        }
    </style>
</head>
<body>

<div class="container">
    <h1>Admin Login</h1>
    <h5>Please fill this form in a decent manner</h5>

    <form action="<%= request.getContextPath() %>/login" method="post">
        <label for="email">Email</label>
        <input type="email" id="email" name="email" required>

        <label for="password">Password</label>
        <input type="password" id="password" name="password" required>

        <input type="submit" value="SUBMIT">
    </form>
    <%
    	
    	String logoutConfirmation = (String) session.getAttribute("logoutConfirmation");
        		System.out.println(logoutConfirmation);
        		if(logoutConfirmation != null && logoutConfirmation.equals("You have been successfully logged out.")) {
    %>  
      	<p style="color: green; margin: 12px 0; font-weight: 600;"><%= logoutConfirmation %></p>
    <%
        }  
    %>
</div>

</body>
</html>
