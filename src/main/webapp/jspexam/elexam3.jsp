<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>EL 테스트</title>
</head>
<body>
<h2>EL 변수</h2>
<hr>
<%-- el 에서 name 이라는 변수에 저장된 객체가 없으므로 아직 값이 출력되지 않음 --%>
name 변수의 값 : ${name}<br>
<% String name="듀크"; %>
name 변수의 값(표현식 태그) : <%= name %><br><%-- 표현식에서 변수는 java 변수 --%>
name 변수의 값(EL) : ${name}<br>

<%-- pageScope 에 name 이라는 이름으로 자바 보관 --%>
<% pageContext.setAttribute("name", "자바");  %>
name 변수의 값 : ${name}<br>
pageScope.name 변수의 값 : ${pageScope.name}<br>
<hr>

<%-- setAttribute은 두번째 아규먼트로 Object, integer 객체로 100 보관 --%>
<% pageContext.setAttribute("number", 100); %>
number 변수의 값 : ${number}<br>
pageScope.number 변수의 값 : ${pageScope.number}<br>
number 변수의 값에 23을 더한 값 : ${ number + 23 }<br>
<%-- 객체를 찾을 수 없으면 0으로 출력 --%>
number 변수의 값에 23을 더한 값 : ${ number1 + 23 }<br>
number 변수의 값에 23을 더한 값 : ${ number1 * 23 }
</body>
</html>

