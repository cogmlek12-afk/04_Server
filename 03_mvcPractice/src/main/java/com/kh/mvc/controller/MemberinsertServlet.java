package com.kh.mvc.controller;

import java.io.IOException;

import com.kh.mvc.model.MemberDAO;
import com.kh.mvc.model.MemberDTO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class MemberinsertServlet
 */
@WebServlet("/member/insert")
public class MemberinsertServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	
	MemberDAO dao = new MemberDAO();
    /**
     * @see HttpServlet#HttpServlet()
     */
 
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 전달 받은 데이터 추출
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		int age = Integer.parseInt(request.getParameter("age"));
		
		MemberDTO m = new MemberDTO(name,email, age);
		
		 dao.insert(m);
		
		response.sendRedirect("/mvc/member/list");
		
	}

}
