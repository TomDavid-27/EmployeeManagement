<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet">
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<form action="EmployeeServlet" method="post">

		 <i class="fa-solid fa-circle-user"></i>
		Name:<input type="text" name="name" required><br> Date Of
		Birth:<input type="date" name="dob" max="<%=java.time.LocalDate.now().minusYears(18)%>" required><br>
		Position:<input type="text" name="position" required><br>
		Department:<input type="text" name="department" required><br>
		<input type="submit" value="Add">

	</form>
	<%
	String error = (String) request.getAttribute("error");

	if (error != null) {
	%>
	<p style="color: red;"><%=error%></p>
	<%
	}
	%>
</body>
</html>