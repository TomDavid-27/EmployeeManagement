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
	<form action="${pageContext.request.contextPath}/EditServlet?id=${emp.id}" method="post">
	<input type="hidden" name="id" value='<c:out value="${emp.id}"></c:out>' required>
		Name:<input type="text" name="name" value='<c:out value="${emp.name}"></c:out>' required><br> 
		Date Of Birth:<input type="date" name="dob" value='<c:out value="${emp.dob}"></c:out>'
			max="<%=java.time.LocalDate.now().minusYears(18)%>" required><br>
		Position:<input type="text" name="position" value='<c:out value="${emp.position}"></c:out>' required><br>
		Department:<input type="text" name="department" value='<c:out value="${emp.department}"></c:out>' required><br>
		<input type="submit" value="Update">

	</form>
</body>
</html>