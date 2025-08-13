<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	String msg = (String) request.getAttribute("msg");
	%>
	<h1 style="color: red"><%=msg%></h1>
	<%
	String imginfo = (String) request.getAttribute("imginfo");
	if (imginfo != null && imginfo.length() != 0) {
		out.print("<img src=\'" + imginfo + "\'>");
	}
	%>
	<br>
	<%
	boolean isFail = (boolean) request.getAttribute("isFail");
	if (isFail) {
	%>
	<a href="clientexam/lottoForm3.html">로또 응모</a>
	<%
	}
	%>
</body>
</html>
