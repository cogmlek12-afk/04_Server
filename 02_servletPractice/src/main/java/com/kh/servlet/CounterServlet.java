package com.kh.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 서블릿의 싱글톤 특성
 * : 서블릿은 톰캣이 최초 요청시 딱한번 객체생성
 *   이후 모든 요청에 대해서는 같은객체로 재사용
 *   
 *   -> 주의할 부분 : 서블릿에 필드선언시 모든 사용자가 한 변수 공유함 / 동시성문제 (사용자1,2가 동시요청시 필드값공유돼서 예상밖결과 발생)
 *   
 */
@WebServlet("/count")
public class CounterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private int count = 0;
       
    /**
     * 요청시 카운트 값 1증가 후 현재 카운트값 출력
     */
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		count++;
		
		response.setContentType("text/html; charset=UTF-8");
		
		response.getWriter().println("현재 count :" + count);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
