<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>/views/book/list.jsp</title>
</head>
<body>
	<div class="container">
		<h1>책 목록입니다.</h1>
		<a href="${pageContext.request.contextPath }/book/new-form">책 추가</a>
		<table>
			<thead>
				<tr>
					<th>번호</th>
					<th>책 제목</th>
					<th>저사</th>
					<th>출판사</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="tmp" items="${list }">
					<tr>
						<td>${tmp.num }</td>
						<td>${tmp.title }</td>
						<td>${tmp.author }</td>
						<td>${tmp.publisher }</td>
						<td>
							<a href="delete?num=${tmp.num }">삭제</a>  
						</td>
						<td>
							<a href="edit?num=${tmp.num }">수정</a>  
						</td>
					</tr>
				</c:forEach>
				
				<a href="${pageContext.request.contextPath }/">인덱스로</a>
			</tbody>
		</table>
	</div>
</body>
</html>