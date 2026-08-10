<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h1> JSP 액션 태그 </h1>

<h3> 액션태그 include </h3>
<jsp:include page="/common/header.jsp"/>
<p> 본문내용영역 </p>
<jsp:include page="/common/footer.jsp"/>


<h3> 액션태그 forward </h3>
<p> 
       <a href="05_action_tags.jsp?go=true">여기</a> 클릭시 forward됨 
</p>


<%
 String go = request.getParameter("go");

if (go != null && go.equals("true")) {
	
	%>
	<jsp:forward page="/02_script_elements.jsp"/>
<% } %>
</body>
</html>









