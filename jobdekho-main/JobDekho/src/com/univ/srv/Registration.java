package com.univ.srv;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.univ.DAO.JobRegDAO;
import com.univ.DTO.JobRegDTO;

/**
 * Servlet implementation class Registration
 */
@WebServlet("/Registration")
public class Registration extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Registration() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		JobRegDTO t1 = new JobRegDTO();
		t1.setUName(request.getParameter("uname"));
		t1.setCity(request.getParameter("city"));
//		t1.setUMob(Integer.parseInt(request.getParameter("umob")));
		t1.setUMob(Integer.parseInt(request.getParameter("umob")));
		t1.setEmail(request.getParameter("email"));
		t1.setStream(request.getParameter("stream"));
		t1.setEdu(request.getParameter("edu"));
		t1.setUnm(request.getParameter("unm"));
		t1.setPw(request.getParameter("pw"));
		
		JobRegDAO data = new JobRegDAO();
		int x = data.insert(t1);
		if(x==1) {
			response.sendRedirect("login.jsp");
		}else {
			response.sendRedirect("reg.jsp");
		}
		
		PrintWriter pw = response.getWriter();
		pw.println("name");
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
