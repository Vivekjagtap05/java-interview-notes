<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>student informantion </title>
</head>

<body>

<h1 style='color:red;'>add new student</h1>
<form action='SaveServlet' method='post'>
<table>
<tr><td>Name:</td><td><input type='text' name='name'/></td></tr>
<tr><td>password:</td><td><input type='text' name='password'/></td></tr>
<tr><td>email:</td><td><input type='text' name='email'/></td></tr>
<tr><td colspan="2"><input type='submit' value='save detiials'/></td></tr>
</table>
</form>
<button>save</button>
<button>delete</button>
<button>update</button>
</body>
</html>