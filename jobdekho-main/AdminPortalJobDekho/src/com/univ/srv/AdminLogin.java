package com.univ.srv;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.univ.DAO.AdminDAO;
import com.univ.DTO.AdminLoginDTO;

/**
 * Servlet implementation class AdminLogin
 */
@WebServlet("/AdminLogin")
public class AdminLogin extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public AdminLogin() {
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
		
		
		AdminLoginDTO t1 = new AdminLoginDTO();
		
		t1.setUnm(request.getParameter("unm"));
		t1.setPw(request.getParameter("pw"));
		
		AdminDAO data = new AdminDAO();
		List lt = data.checkAdminLogin(t1);
		if(lt==null || lt.isEmpty()) {
			response.sendRedirect("AdminLogin.jsp");
			
		}else {
			hs = request.getSession(true);
			hs.setAttribute("user",lt);
			response.sendRedirect("Adminindex.jsp");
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
