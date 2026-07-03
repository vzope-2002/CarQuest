package com.carquest.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class User_Register_Servlet
 */
@WebServlet("/User_Login_Register_Servlet")
public class User_Login_Register_Servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public User_Login_Register_Servlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	PreparedStatement ps;
	private void registerUser(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String mobile = request.getParameter("mobile-no");
		String password = request.getParameter("password");
		String confirm_password = request.getParameter("confirm-password");
		
		try {
			
			Connection con = Database_Connectivity.getDatabaseConnection();

			ps = con.prepareStatement(
					"INSERT INTO user (username, email, phone_no, password, re_pass) VALUES (?, ?, ?, ?, ?)");
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setString(3, mobile);
			ps.setString(4, password);
			ps.setString(5, confirm_password);

			ps.execute();
			
			con.close();
			ps.close();
			//System.out.println("Record inserted");
			
			
			/*
			 * int a = ps.executeUpdate(); System.out.println("a = " + a);
			 */
			//System.out.println("Record inserted");
			
			  try { 
				  Send_Email.userRegMail(name, email); 
			  } catch (Exception e) { 
				  // TODO Auto-generated catch block e.printStackTrace(); 
			 }
			 
			response.sendRedirect("user-login.html");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	private void loginUser(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		
		try {
			Connection con = Database_Connectivity.getDatabaseConnection();
			ps=con.prepareStatement("SELECT * FROM user WHERE email = ? AND password = ?");
			ps.setString(1, email);
			ps.setString(2, password);
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
                // User authenticated, redirect to success page
				
				// If login is successful, retrieve user ID from the result set
				Cookie ckwho = new Cookie("who","user");
				Cookie ckpass = new Cookie("pass",password);
				//System.out.println(ckpass.getValue());
				ckwho.setPath("/");
				ckpass.setPath("/");
				response.addCookie(ckwho);
				response.addCookie(ckpass);
               
                String uemail = rs.getString("email");

                // Create a session and store user ID attribute
                HttpSession session = request.getSession(true);
                session.setAttribute("email", uemail);
                
                //System.out.println(session.getValue("email"));
                

                request.getRequestDispatcher("user-profile.jsp").include(request, response);
            } else {
                // User not found, redirect to login page
            	request.getRequestDispatcher("user-login.html").include(request, response);
            }
			
			rs.close();
			ps.close();
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// response.getWriter().append("Served at: ").append(request.getContextPath());
		PrintWriter out = response.getWriter();
		
		String action = request.getParameter("action");
		System.out.println(action);
		if(action==null) {
			System.out.println("Error");
		}else {
			System.out.println("Proceed...");
		}
		
		switch(action) {
		case"register":
			registerUser(request, response);
			break;
		case"login":
			loginUser(request, response);
			break;
		default:
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			break;
		}
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {

		//doGet(request, response);
	}

}
