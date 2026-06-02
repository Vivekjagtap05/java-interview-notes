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
<%
String name = request.getParameter("name");
String email = request.getParameter("email");
String password = request.getParameter("password");

Class.forName("com.mysql.cj.jdbc.Driver");
Connection con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/college",
    "root",
    "Root"
);

PreparedStatement ps = con.prepareStatement(
    "insert into register(name,email,password) values(?,?,?)"
);

ps.setString(1, name);
ps.setString(2, email);
ps.setString(3, password);

ps.executeUpdate();

con.close();
%>
</body>
</html>