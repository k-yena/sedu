<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" import="java.time.LocalDate"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%request.setCharacterEncoding("utf-8");%>
	<h1 style="color:blue"><%=request.getParameter("stname")%>님의 예약 내용</h1>
	<hr>
	<ul>
		<li>선택한 룸 : <%=request.getParameter("room")%>
		</li>
		<%
		String addRequest[] = request.getParameterValues("add");
		String Date = request.getParameter("day");
		LocalDate date = LocalDate.parse(Date); 
		%>
		<li>추가 요청 사항 : 
		<%if (addRequest != null && addRequest.length != 0) {
			for (int i = 0; i < addRequest.length; i++) {
				out.print(addRequest[i]);
			if (i != addRequest.length - 1) {
				out.print(", ");
				}
 			}
 		}%> 
		</li>
		<li>예약날짜 : <%=date.getYear()%>년 
					<%=date.getMonthValue()%>월 
					<%=date.getDayOfMonth()%>일
		</li>
	</ul>
</body>
</html>