<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>/views/member/list.jsp</title>
<%-- /WEB-INF/include/resource.jsp 페이지 --%>    
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr" crossorigin="anonymous">
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js" integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q" crossorigin="anonymous"></script>

</head>
<body>
	<div class="container">
			<a href="${pageContext.request.contextPath }/member/new-form">회원추가</a>
		<h1>회원목록입니다</h1>
		<table>
			<thead>
				<tr>
					<th>번호</th>
					<th>이름</th>
					<th>주소</th>
					<th>수정</th>
					<th>삭제</th>
				</tr>
			</thead>
			<tbody>
			<%--  
				"list" 라는 키값으로 담긴 데이터는 list<MemberDto> 이다
				따라서 tmp 는 MemberDto type이다
				tmp.getNum() 하면 번호를 얻어 낼수 있는데 EL 에서는 tmp.num 해도 자동으로 getter 메소드를 
				호출한다
			--%>
				<c:forEach var="tmp" items="${list }">
					<tr>
						<td>${tmp.num }</td>
						<td>${tmp.name }</td>
						<td>${tmp.addr }</td>
						<td>
							<a href="delete?num=${tmp.num }">삭제</a>  <!-- /member/delete -->
						</td>
						<td>
							<a href="edit?num=${tmp.num }">수정</a>  <!-- /member/edit -->
						</td>
					</tr>
				</c:forEach>
				<a href="${pageContext.request.contextPath }/">인덱스로</a>
			</tbody>
		</table>
	</div>
</body>
</html>