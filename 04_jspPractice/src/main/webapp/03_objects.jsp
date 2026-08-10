<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
     <h1>JSP 내장 객체</h1>
     
     <%
        String name = request.getParameter("name");
     if (name == null || name.isEmpty ()) {
    	 name = "게스트"; 
     }
    	 
     %>
     
     <h3>request - 요청 파라미터</h3>
     <p> name : <%= name %> </p>
     
     <%
        session.setAttribute("userName", name);
     %>
     <h3>session - 사용자별 분리된 저장소</h3>
     <p> userName : <%=session.getAttribute("userName") %> </p>
     
     <%
        Integer visitCount = (Integer)application.getAttribute("visitCount");
     
     // 서버 시작 후 처음에는 null값일 것임 => 0으로 초기화
    		 if(visitCount == null) {
    			 visitCount = 0;
    		 }
     
     visitCount++; 
     application.setAttribute("visitCount", visitCount);
     %>
     <h3>application - 모든 사용자가 공유하는 저장소</h3>
     <p> visitCount : <%= visitCount %> </p>
     
     <a href="/jsp">첫 페이지 ..모</a>
</body>
</html>