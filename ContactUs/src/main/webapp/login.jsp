<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Insert title here</title>
</head>
<body>

<div >
    <h1>Contact Us</h1>
    <h5>Please fill this form in a decent manner</h5>
</div>
<div>
    <form action="login" method="post">
        <label for="email">Email</label>
        <input type="email" id="email" name="email" required><br>
        <label for="password">Message</label>
        <textarea id="password" name="password" required></textarea>
        <input type="submit" value="SUBMIT">
    </form>

</div>

</body>
</html>