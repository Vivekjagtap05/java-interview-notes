<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<html>
<head>
    <title>Send Email</title>
</head>
<body>
<h2>Email Sending Form</h2>
<form action="sendEmail" method="post">
    To Email: <input type="email" name="to" required><br><br>
    Subject: <input type="text" name="subject" required><br><br>
    Message:<br>
    <textarea name="message" rows="5" cols="30"></textarea><br><br>
    <input type="submit" value="Send Email">
</form>
</body>
</html>
