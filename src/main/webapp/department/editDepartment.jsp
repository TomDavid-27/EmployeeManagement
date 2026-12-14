<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="${pageContext.request.contextPath}/editDepartment?id=${dep.id}" method="post">

	<input type="hidden" name="id" value='<c:out value="${dep.id}"></c:out>' required>
		Name:<input type="text" name="name" value='<c:out value="${dep.name}"></c:out>' required><br> 
		Description:<input type="text" name="description" value='<c:out value="${dep.description}"></c:out>' required><br>
		
		<input type="submit" value="Update">

	</form>
</body>
</html>