package com.kh.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 기본 서블릿 구조
 * 
 * @단어 : 어노테이션 - 컴파일러(서버)에게 전달하는 특별한 주석
 *                 어노테이션 마다 컴파일러나 서버가 특정동작을 자동으로 수행해쥼
 *                 
 * @WebServlet(요청받을_주소)
 * : 이 서블릿이 어떤 주소로 요청을 받아 처리할 건지 매핑(연결)
 * 
 * 
 * HttpServlet 상속
 * : HttpServlet 상속을 받아야 서블릿 컨테이너(Tomcat)이 이 클래스를 서블릿으로 인식
 * 
 *  */
@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HelloServlet() {
        // 
    	super();
        // TODO Auto-generated constructor stub
    }

	/**
	 *  doGet : GET방식으료 요청왔을때 실행
	 *  브라우저 주소청아 URL 직접입력
	 *  
	 *  @param request 클라이언트가 보낸 요청정보를 담고있는 객체
	 *  
	 *  @param response 클라이언트한테 응답할 떄 사용되는 객체 
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// response.getWriter().append("Served at: ").append(request.getContextPath());
		
		// 응답 데이터(컨텐츠) 타입과 인코딩을 설정해주도록 할게요
		response.setContentType("text/html; charset=UTF-8");
		
		// response.getWriter() : 응답본문(body)에 텍스드를 직접 쓸수있는 PrintWriter 객체 반환
		PrintWriter out = response.getWriter();
		
		out.println("<h1>Hello, Servlet! </h1>");
		out.println("hello 요청에 대한 응답화면");
		
	}

	/**
	 * doPost : POST 방식으로 요청왔을때 실행되는 메소드
	 * 
	 * 현재코드 기준으로 doGet() 호출해서 GET/POST 모두 같이 처리되도록 작성되있음
	 * get, post 처리 로직이 동일한경우 이 방식 적용가능
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}




















