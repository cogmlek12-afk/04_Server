package com.kh.mvc.controller;

import java.io.IOException;
import java.util.List;

import com.kh.mvc.model.MemberDAO;
import com.kh.mvc.model.MemberDTO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class MemberListServlert
 */
@WebServlet("/member/list")
public class MemberListServlert extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		MemberDAO dao = new MemberDAO();
		List<MemberDTO> list = dao.findAll();
		
		request.setAttribute("memberList", list);
		
		
		
		
		
		request.getRequestDispatcher("/WEB-INF/views/member/list.jsp")
		.forward(request, response);
	}

}
