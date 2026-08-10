package com.kh.servlet.responsetype;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * forward : 서버 내부 전달
 * - 서블릿이 요청을 받아 처리한 뒤, 화면 응답을 다른 자원(jsp등)에게 넘기는 방식
 * - 이 전달은 서버 내부에서만 동작되며, 브라우저는 이 과정을 알 수 없음.
 * - 따라서 브라우저의 URL 주소창은 변경안됨
 * 
 * request.setAttribute(key, value)
 * - request 객체에 데이터 담아두면 forward로 이동한 페이지에서도 그데이터 사용가능
 * - 단, 같은요청안에서만 데이터유지
 * 
 * 처리 위치 : 서버내부
 * URL 변경 : 안됨 
 * 요청 횟수 : 1번
 * request : 유지됨 -> 데이터 공유 가능
 *  */
@WebServlet("/forwardTest")
public class ForwardTestServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ForwardTestServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//* request 객체에 데이터 저장
		//          request.setAttribute(키값, 저장할 데이터)
		request.setAttribute("message", "서블릿에서 저장한 데이터 @@");
		
		//* result.jsp 페이지로 포워딩
		//        request.getRequestDispatcher(경로) => 지정한 자원으로 요청을 넘길 준비
        //        .forward(request, response)      => 실제로 request, response 객체를 그대로 해당 자원에게 전달
	    request.getRequestDispatcher("/result.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
