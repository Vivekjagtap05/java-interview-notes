<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%@ page import="java.sql.*" %>
<%
int id = Integer.parseInt(request.getParameter("id"));
Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root","Root");
PreparedStatement ps = con.prepareStatement("SELECT * FROM files WHERE id=?");
ps.setInt(1,id);
ResultSet rs = ps.executeQuery();
if(rs.next()){
    String path = rs.getString("path");
    response.setHeader("Content-Disposition","attachment;filename="+rs.getString("name"));
    java.nio.file.Files.copy(java.nio.file.Paths.get(path), response.getOutputStream());
}
%>

</body>
</html>