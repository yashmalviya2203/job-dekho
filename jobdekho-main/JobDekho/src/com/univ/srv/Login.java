package com.univ.srv;

import java.io.IOException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.util.*;
import com.univ.DAO.JobRegDAO;
import com.univ.DTO.JobRegDTO;

/**
 * Servlet implementation class Login
 */
@WebServlet("/Login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Login() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession hs = request.getSession(false);
		if(hs!=null) {
			hs.invalidate();
		}
		
		
		JobRegDTO t1 = new JobRegDTO();
		
		t1.setUnm(request.getParameter("unm"));
		t1.setPw(request.getParameter("pw"));
		
		JobRegDAO data = new JobRegDAO();
		List lt = data.checkLogin(t1);
		if(lt==null || lt.isEmpty()) {
			response.sendRedirect("login.jsp");
			
		}else {
			hs = request.getSession(true);
			hs.setAttribute("user",lt);
			response.sendRedirect("index.jsp");
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
