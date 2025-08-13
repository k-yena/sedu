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
	int[] basket = (int[]) session.getAttribute("basket");
	String msg = (String) request.getAttribute("msg");
	
		if (basket != null) {%>
			<h1>선택한 상품 리스트</h1>
			<hr>
			<ul>
			<%for (int i = 0; i < basket.length; i++) {
				if (i == basket.length - 1) {%>
				<li>p0<%=i + 1%> : <%=basket[i]%>개</li>
				<%} else {%>
				<li>p00<%=i + 1%> : <%=basket[i]%>개</li>
				<%}
			}%>	
			</ul>
			<a href="/sedu/basket">상품비우기</a>			
		<%}else{
			out.print("<h2>"+msg+"</h2>");%>
		<%}%>
	<br>
	<a href="clientexam/productlog.html">상품선택하기</a>
</body>
</html>