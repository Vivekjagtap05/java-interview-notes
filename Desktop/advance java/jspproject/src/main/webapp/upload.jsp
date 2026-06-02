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
<form action="upload.jsp" method="post" enctype="multipart/form-data">
  Select file: <input type="file" name="file"><br>
  <input type="submit" value="Upload">
</form>

<%
//if(request.getMethod().equalsIgnoreCase("POST")){
 //   Part filePart = request.getPart("file");
   // String fileName = filePart.getSubmittedFileName();
  //  String path = application.getRealPath("/uploads/"+fileName);
  //  filePart.write(path);
out.println("hello");
  //  Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb","root","Root");
   // PreparedStatement ps = con.prepareStatement("INSERT INTO files(name,path) VALUES(?,?)");
   // ps.setString(1,fileName); ps.setString(2,path);
   // if(ps.executeUpdate()>0){
        //out.println("File uploaded successfully!");
   // }
//}
%>

</body>
</html>