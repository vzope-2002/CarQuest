package com.carquest.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Update_User
 */
@WebServlet("/Update_User")
public class Update_User extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Update_User() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String mobile = request.getParameter("mobile");
		String pass = request.getParameter("password");
		String re_pass = request.getParameter("re-password");
		
		
			try {
				Connection con = Database_Connectivity.getDatabaseConnection();
				PreparedStatement ps=con.prepareStatement("UPDATE user SET username = ?, phone_no = ?,password = ?,re_pass = ? WHERE email = ?");
				ps.setString(1, name);
				//ps.setString(2, email);
				ps.setString(2, mobile);
				ps.setString(3, pass);
				ps.setString(4, re_pass);
				ps.setString(5, email);
				ps.executeUpdate();
				request.getRequestDispatcher("user-profile.jsp").forward(request, response);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}

}
