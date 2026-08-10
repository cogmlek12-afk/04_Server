<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ page import="java.util.Date" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
       <h1>JSP 지시어</h1>
       
       <h3>1)page 지시어로 import</h3>
       <p>
        현재시각 : <%= new Date() %>
        </p>
        
        <h3>2) include 지시어로 공통 헤어/푸터 포함하기</h3>
        <p>
        include 지시어는 컴파일 시점에 파일내용 그대로 해당 영역에 붙여넣는 방식
        </p>
        <%@ include file="/common/header.jsp" %>
        <p>여기는 본문 내용입니당</p>
        <%@ include file="common/footer.jsp" %>
        
        <h3>3) taglib 지시어 </h3>
        <p>
        taglib 지시어는 다른 라이브러리를 연결하고자 할 때 사용. <br>
        prefix (prefix="c")를 설정하면, c:태그명과 같이 jsp 코드를 작성할 수 있음.
        </p>
        
        <h3>4) 주석 &lt;%-- --%&gt;</h3>
      <%--JSP주석은 서버에서 처리되므로 최종 HTML에는 포함안됨 --%>
      <!-- HTML주석은 브라우저로 전송되므로 개발자 도구에서 확인 가능 -->
      
         <a href="/jsp">첫 페이지로 이동 .. . </a>
</body>
</html>