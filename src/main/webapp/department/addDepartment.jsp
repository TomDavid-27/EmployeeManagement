<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="${pageContext.request.contextPath}/DepartmentServlet"
		method="post">

		Department Name :<input type="text" name="name" required><br>
		Enter Description :<input type="text" name="description" required><br>

		<input type="submit" value="Enter">

	</form>
</body>
</html>