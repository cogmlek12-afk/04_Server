package com.kh.servlet.cookie;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;





@WebServlet("/getCookie") 
public class GetCookiesServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;



protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
 Cookie[] cookies = request.getCookies();
 
 String nickname = "Unknown";// null 체크
 if (cookies != null) {
     // 반복문으로 쿠키배열을 순회
     for(Cookie c : cookies) {// 쿠키 이름(key) 조회 : getName()// 쿠키 이름이 "nickname"인 것을 찾기
         if(c.getName().equals("nickname")) {// 쿠키 이름에 대한 값 조회 :getValue()
             nickname = c.getValue();
             break;}}}
 
 response.setContentType("text/html; charset=UTF-8");
 response.getWriter().println("<h3> nickname: " + nickname + "</h3>");}

    // 브라우저 결과 출력
       
}

