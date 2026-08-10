<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ page import="com.kh.model.MemberDTO" %>
    
    <%
     request.setAttribute("name","오범영");
     request.setAttribute("age","29");
     
     MemberDTO m = new MemberDTO("오범영", 29);
     request.setAttribute("member",m);
     
     java.util.List<String> list = new java.util.ArrayList<>();
     list.add("테스트");
     request.setAttribute("list", list);
 %>
 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h1> EL 문법 </h1>

<h3> 기존 JSP 문법 vs EL 문법 </h3>
<p>
표현식 (name) : <%= request.getAttribute("name") %>

</p>
<p>
EL (name) : ${ name }
</p>

<h3> EL 탐색 범위 </h3>
<h4> 
pageScope -> requestScope -> sessionScope -> applicationScope
</h4>
<p>
${ name } : 범위 지정 없이 특정 값을 검색 시, 순차적으로 찾아서 출력을 해줄거에용
</p>
<p>
${ sessionScope.name } : 특정 스코프를 명시적으로 지정, 해당 스코프에서만 찾아서 출력 
</p>

<h3>객체에서 필드값에 접근 (getter)</h3>

<p> 이름 : ${ member.name } </p>
<p> 이름 : ${ member.age } </p>

<h3> EL 연산자 </h3>
<p> 산술 연산 : 1+2 = ${ 1+2 }</p>
<p> 비교 연산 : 삼항연산자.. 조건식 ? 참일때 값 : 거짓일때 값 => ${age >= 20 ? "성인" : "미성년자" }</p>
<p>
 empty 연산 (리스트에 값이 비어있는지 확인) : ${ empty list }
 
</p>


</body>
</html>












