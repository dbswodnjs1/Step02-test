<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>/views/book/update.jap</title>
</head>
<body>
	<div class="container">
		<p>
			<strong>${param.title }</strong> 의 책 정보를 수정 했습니다.
			<a href="${pageContext.request.contextPath }/book/list">목록보기</a>
		</p>
		
	</div>
</body>
</html>