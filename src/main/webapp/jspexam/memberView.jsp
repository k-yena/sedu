<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" import="model.MemberDTO"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>회원 정보</h1>
	<hr>
	<%
	MemberDTO dto = (MemberDTO) request.getAttribute("dto");
	%>
	<ul>
		<li>회원 이름 : <%=dto.getName()%></li>
		<li>회원 계정 : <%=dto.getId()%></li>
		<li>회원 암호 : <%=dto.getPassword()%></li>
		<li>회원 전화번호 : <%=dto.getNumber()%></li>
	</ul>

	<ul>
		<li>회원 이름 : ${ dto.name }</li>
		<li>회원 계정 : ${ dto.id }</li>
		<li>회원 암호 : ${ dto.password }</li>
		<li>회원 전화번호 : ${ dto.number }</li>
	</ul>

</body>
</html>