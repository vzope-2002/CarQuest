package com.carquest.servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class SetProfileServlet
 */
@WebServlet("/SetProfileServlet")
public class SetProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SetProfileServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		Cookie[] cookies = request.getCookies();
		String name = null;
		        if (cookies != null) {
		        	for (Cookie cookie : cookies) {

		        		if(cookie.getName().equals("who")) {
		        			name= cookie.getValue();
		        			System.out.println(name);
		        			break; 
		        		} 
		        	 }
		        }// end of loop
		        
		        if(name.equals("owner")) {
		        	request.getRequestDispatcher("owner-profile.jsp").include(request, response);
		        }else {
		        	request.getRequestDispatcher("user-profile.jsp").include(request, response);
		        }
			
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub


	}
}
