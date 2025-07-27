<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%-- /WEB-INF/include/navbar2.jsp --%>
<%
	//navbar.jsp 페이지가 어떤 페이지에 include 되었는지 파라미터 읽어오기
	String thisPage=request.getParameter("thisPage");// "index" or "member" or "book"
	//로그인된 userName 이 있는지 읽어와 본다
	String userName=(String)session.getAttribute("userName");
%>
	<nav class="navbar navbar-expand-md bg-success" data-bs-theme="dark">
		<div class="container">
			<a class="navbar-brand" href="${pageContext.request.contextPath }/">종복치킨</a>
			<button class="navbar-toggler" type="button"
				data-bs-toggle="collapse" data-bs-target="#navbarNav">
				<span class="navbar-toggler-icon"></span>
			</button>
			
				
	            <!-- 오른쪽 사용자 메뉴 -->
	            <ul class="navbar-nav">
                <%if (userName == null) {%>
	                <li class="nav-item">
	                    <a class="btn btn-outline-light btn-sm me-2"
	                       href="${pageContext.request.contextPath }/user2/loginform2.jsp">로그인</a>
	                </li>
	                <li class="nav-item">
	                    <a class="btn btn-warning btn-sm"
	                       href="${pageContext.request.contextPath }/user2/signup-form2.jsp">회원가입</a>
	                </li>
                <%}else {%>
	                <li class="nav-item  me-2">
					    <a class="nav-link  p-0"
					       href="${pageContext.request.contextPath}/user2/info2.jsp">
					        <strong><%= userName %></strong>
					    </a>
					</li>
	                <li class="nav-item me-2">
	                    <span class="navbar-text">Signed in</span>
	                </li>
	                <li class="nav-item">
	                    <a class="btn btn-danger btn-sm"
	                       href="${pageContext.request.contextPath }/user2/logout2.jsp">로그아웃</a>
	                </li>
                <%}%>
                </ul>
			</div>
		</div>
	</nav>
	
	
	
	
	
	
	
	
	