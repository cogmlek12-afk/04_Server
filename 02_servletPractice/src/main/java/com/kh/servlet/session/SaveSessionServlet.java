package com.kh.servlet.session;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * 세션 : 데이터를 서버쪽에 저장하는 방식 (쿠키는 클라이언트에 저장)
 * 클라이언트한테는 세션구분위해 고유식별자 (JSESSIONID)를 쿠키형태로 전달
 * 이후 클라이언트는 요청마다 JSESSIONID 쿠키보냄, 서버는 식별자를 통해 어떤 세션인지 찾아냄
 * 
 */
@WebServlet("/saveSession")
public class SaveSessionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 현재 요청에 연결된 세션 가져오기 (없으면 새로 생성)
		//           request.getSession()
		//          => 최초 호출 시 내부적으로 JSESSIONID쿠키가 자동으로 클라이언트한테 발급
		HttpSession session = request.getSession();
		
		session.setAttribute("lunchmenu", "초밥");
		
		response.setContentType("text/html; charset=UTF-8");
		response.getWriter().println("세션 저장 완료");
	}

}
