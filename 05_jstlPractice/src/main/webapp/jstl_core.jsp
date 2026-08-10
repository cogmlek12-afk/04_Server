<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
    <%@ page import="java.util.List, java.util.ArrayList" %> 
    <%@ page import="com.kh.model.MemberDTO"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
          <h1>JSTL Core Library</h1>

      <%-- ========= 변수 ========== --%>
      <h3> 변수 (c:set / c:remove / c:out)</h3>
      <%--
      c:set
         -EL 변수를 선언하고 값을 저장
      c:remove
         - 
      c:out
         -  
       --%>
       <c:set var="num1" value="10" />
       num1 : ${ num1 } <br>
       
       <c:set var="num2" value="20" scope="request"/>
       <%-- scope : page / request / session / application --%>
       num2 : ${num2 } <br> 
       
       <c:set var="result" scope="session" value="${num1 +num2 }" />
       result : ${result } <br>
       
       <c:remove var="num2" scope="request" />
        num2 : ${ num2 } <br>
        
        <c:remove var="result" scope="request"/>
       result : ${ result } <br>
       
       <c:remove var="result" /> <%-- 모든 영역에서 result 변수 삭제 --%>
       result : ${ result } <br>
       
       result (c:out) : <c:out value="${ result }" /> <br>
        result (c:out + default) : <c:out value="${result}" default="없음"/> <br>
        
        <hr>
        
        <%-- ==========조건문========= --%>
        <h3> 조건문 - if (c:if test="조건식")</h3>
        
        <%-- 기존 스크립틀릿 --%>
        <% if (10 > 20) { %>
            <strong>10이 20보다크다</strong>
        <% }  %>
        
        <%-- jstl core lib --%>
        <c:if test="${ 10 > 20 }">
         <strong>10이 20보다 크다</strong>
        </c:if>        
        
        <c:set var="n1" value="10"/>
        <c:set var="n2" value="20"/>
        
        <c:if test="${ n1 > n2 }">
        <p>n1이 n2보다 크다</p>
        </c:if>
        
         <c:if test="${ n1 < n2 }">
        <p>n2이 n1보다 크다</p>
        </c:if>
        
        <c:set var="color" value="red" />
        <c:if test="${color == 'red' }">
        <p style="color=${color}" >${color}</p>
        </c:if>
        
        <h3> 조건문 - 다중 분기 (c:choose / c:when / c:otherwise)</h3>
        
        <c:choose>
        
        <c:when test="${ n1>30 }">
                <p> n1이 30보다 큼</p>
        </c:when>
        
        <c:when test="${ n1>20 }">
                <p> n1이 20보다 큼</p>
        </c:when>
        
        <c:when test="${ n1>9 }">
                <p> n1이 9보다 큼</p>
        </c:when>
        
        <c:otherwise>
        <p> 모든조건에 해당안됨</p>
        </c:otherwise>
        
        
        </c:choose>
        
        
        <%-- =========반복문========= --%>
        
        <h3> 반복문 - c:forEach </h3>
        <p>
        - 횟수만큼 반복 (begin / end / step) <br>
        - 배열, 컬렉션 반복 (items)
        
        </p>
        
        <%-- 1부터 시작해서 10까지 반복(2씩증가) --%>
        <c:forEach var="i" begin="1" end="10" step="2">
           * 반복 : ${ i } <br>
        </c:forEach>

        <c:forEach var="i" begin="1" end="6">
        <h${ i }> h${ i } 제목태그 </h${ i }>
        </c:forEach>
        
        <%-- MemberDTO 객체를 리스트에 추가 --%>
        <%
           List<MemberDTO> list = new ArrayList<>();
        
           list.add(new MemberDTO(1, "김재희", "cogmlek12@naver.com",20));
           list.add(new MemberDTO(1, "김채희", "coglek12@naver.com",22));
           list.add(new MemberDTO(1, "김주희", "comlek12@naver.com",25));
           
        %>
       
       <c:set var="memberList" scope="request" value="<%= list %>" />
       
        <table border="1">
        <thead>
              <tr>
              <th>회원번호</th>
              <th>이름</th>
              <th>이메일</th>
              <th>나이</th>
              </tr>
        </thead>
        <tbody>
        <c:forEach var="m" items="${ memberList }">
              <tr>
              <td>${m.id }</td>
              <td>${m.name }</td>
              <td>${m.email }</td>
              <td>${m.age }</td>
              </tr>
        </c:forEach>
        </tbody>
        </table>
</body>
</html>