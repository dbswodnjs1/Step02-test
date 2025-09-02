<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
	// request객체에 특정 key 값으로 담긴 정보 추출하기
	String orgFileName = (String)request.getAttribute("orgFileName");
	String saveFileName = (String)request.getAttribute("saveFileName");
	long fileSize=(long)request.getAttribute("fileSize");




%>




<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>test/xx.jsp</title>
</head>
<body>
	<div class="contaniner">
		<p>xx가 응답합니다</p>
		<p>원본 파일명 : <%=orgFileName %></p>
		<p>저장 파일명 : <%=saveFileName %></p>
		<p>파일의 크기 : <%=fileSize %></p>
		
		<%-- el 을 이용하면 casting 필요 없이 바로 추출 할 수도 있다 --%>
		<p>원본 파일명 : ${requestScope.orgFileName }</p>
		<p>저장 파일명 : ${requestScope.saveFileName }</p>
		<%-- requestScope. 은 새략 가능! --%>
		<p>파일의 크기 :${fileSize}</p>
		
		<a href="${pageContext.request.contextPath }/test/download?orgFileName=${orgFileName}&fileSize=${fileSize}">다운로드</a>
		
	</div>
</body>
</html>