package com.kh.servlet.responsetype;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * redirect : 클라이언트의 재요청 방식 - 서버가 클라이언트한테 이주소로 다시요청하라고 지시하는 방식
                                - 브라우저에서는 지시받으면 새로운 get 요청을 해당 url로 다시보냄
                                - 따라서 브라우저의 url 주소창이 변경됨
                                
   처리 위치 : 클라이언트가 새요청보냄
   url 변경 : 변경됨
   요청 횟수 : 2회(최초1 재요청2)
   request : 데이터 사라짐 => 새요청이라서 기존데이터 없음
                        
 */                             
@WebServlet("/redirectTest")
public class redirectTest extends HttpServlet {
	private static final long serialVersionUID = 1L;
   /**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.sendRedirect("result.jsp");
	}

}
