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
            background-color: whitesmoke;
            color: #222;
            margin: 24px;
        }
        .container {
            max-width: 480px;
            margin: 40px auto;
            background-color: white;
            border: 1px solid lightgray;
            padding: 18px;
        }
        h1 {
            font-size: 22px;
            margin: 0 0 6px;
            color: dimgray;
        }
        h5 {
            margin: 0 0 16px;
            color: gray;
            font-weight: normal;
        }
        form {
            display: block;
        }
        label {
            display: block;
            margin: 10px 0 4px;
        }
        input[type="text"],
        input[type="email"],
        textarea {
            width: 100%;
            padding: 8px;
            border: 1px solid #ccc;
            box-sizing: border-box;
            border-radius: 3px;
        }
        textarea {
            min-height: 100px;
            resize: vertical;
        }
        input[type="submit"] {
            margin-top: 12px;
            padding: 10px 14px;
            border: none;
            background-color: dodgerblue;
            color: white;
            cursor: pointer;
            border-radius: 3px;
        }
        input[type="submit"]:hover {
            background-color: deepskyblue;
        }

        /* small-screen tweak */
        @media (max-width: 480px) {
            .container { margin: 20px; padding: 14px; }
            h1 { font-size: 20px; }
        }
    </style>
</head>
<body>

<div class="container">
    <h1>Contact Us</h1>
    <h5>Please fill this form in a decent manner</h5>

    <form action="contactus/submit" method="post">
        <label for="name">Full Name</label>
        <input type="text" id="name" name="name" required>

        <label for="email">Email</label>
        <input type="email" id="email" name="email" required>

        <label for="message">Message</label>
        <textarea id="message" name="message" required></textarea>

        <input type="submit" value="SUBMIT">
    </form>
    <% 
    	String queryStatusMessage = (String) request.getAttribute("queryStatusMessage");
    	if (queryStatusMessage!=null && queryStatusMessage.equals("Data submitted successfully!")) {
	%>
    	<p style="color: green; margin: 12px 0; font-weight: 600;"><%= queryStatusMessage %></p>
	<% 
    	} else if (queryStatusMessage!=null && queryStatusMessage.equals("Something went wrong!")) {
    %>		
    	<p style="color: red; margin: 12px 0; font-weight: 600;"><%= queryStatusMessage %></p>
    <%	
    	}
	%>
</div>

</body>
</html>
