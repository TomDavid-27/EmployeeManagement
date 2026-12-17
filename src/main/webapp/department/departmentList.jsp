<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<style>
table {
	border-collapse: collapse;
	width: 100%;
}

th, td {
	border: 1px solid black;
	padding: 8px;
}
</style>
<body>
	<table>
		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Description</th>

		</tr>
		<c:forEach var="dep" items="${departments}" varStatus="status">
			<tr>
				<td>${status.count}</td>
				<td>${dep.name}</td>
				<td>${dep.description}</td>

				<td><a
					href="${pageContext.request.contextPath}/editDepartment?id=${dep.id}">Edit</a>
					| <a
					href="${pageContext.request.contextPath}/deleteDepartment?id=${dep.id}">Delete</a>

				</td>
			</tr>
		</c:forEach>
	</table>
</body>
</html>