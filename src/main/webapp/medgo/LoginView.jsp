<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" import="med_model.LoginDTO"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	LoginDTO dto = (LoginDTO) request.getAttribute("dto");
	%>
	<%=dto.getEmail()%> 약국
	<br>
	<a href="/sedu/medgo/main.html">로그아웃</a>
</body>
</html>