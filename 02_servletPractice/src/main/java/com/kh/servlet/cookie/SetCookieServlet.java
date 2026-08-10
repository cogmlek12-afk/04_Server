package com.kh.servlet.cookie;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 쿠키 : 작은 데이터 조각
 * 활용 예) 자동 로그인, 최근 본 상품, 오늘하루보지않기 팝업 등
 * 
 */
@WebServlet("/setCookie")
public class SetCookieServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		Cookie cookie = new Cookie("nickname", "oby");
		
		// 유효시간 설정 (단위 :초)
		
	   cookie.setMaxAge(60*60);
	// 설정안하면 브라우저 닫는순간 쿠키 없어짐 (세션쿠키)

	   cookie.setPath("/");
	   
	   response.addCookie(cookie);
	   // => 브라우저는 이 쿠키를 받아 로컬에 저장해두고, 이후 요청마다 자동으로 보내쥬움
	   
	   response.setContentType("text/html; charset=UTF-8");
	   response.getWriter().println("쿠키 저장 완료");
	   
	   
	}
	

}
