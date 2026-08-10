package com.kh.servlet.session;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Servlet implementation class getsessionservlet
 */
@WebServlet("/getSession")
public class getsessionservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		
		HttpSession session = request.getSession();
		
		String menu = (String) session.getAttribute("lunchmenu");
		// -> getAttribute() 반환타입잉 오브젝트이므로 저장된 타입 (String)으로 강제 형변환
		response.setContentType("text/html; charset=UTF-8");
		PrintWriter out = response.getWriter();
		
		if (menu != null) {
			out.println("오점메 :" + menu);
		} else {
			out.println(" 굶음 ");
		}
	}

}
