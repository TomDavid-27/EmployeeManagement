<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<tr>
		<th>ID :</th>
		<td>${employee.id}</td>
	</tr><br>

	<tr>
		<th>Name :</th>
		<td>${employee.name}</td>
	</tr><br>

	<tr>
		<th>Date of Birth :</th>
		<td>${employee.dob}</td>
	</tr><br>

	<tr>
		<th>Position :</th>
		<td>${employee.position}</td>
	</tr><br>

	<tr>
		<th>Department :</th>
		<td>${employee.department}</td>
	</tr><br>

	<a href="${pageContext.request.contextPath}/EmployeeServlet"
		class="btn btn-secondary">
</body>
</html>