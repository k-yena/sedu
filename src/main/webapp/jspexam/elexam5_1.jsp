<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>EL 테스트</title>
</head>
<body>
<h2>저장된 객체 추출</h2>
<hr>
pageScope 객체에서 추출 : ${ pageScope.msg }<br>
requestScope 객체에서 추출 : ${ requestScope.msg }<br>
sessionScope 객체에서 추출 : ${ sessionScope.msg }<br>
applicationScope 객체에서 추출 : ${ applicationScope.msg }<br>
<hr>
<%-- el 에서의 변수 msg 는 어딘가에 보관되어있는 객체의 이름 --%>
msg 추출 : ${msg}<br>
</body>
</html>



