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
 * Servlet implementation class Update_Owner
 */
@WebServlet("/Update_Owner")
public class Update_Owner extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Update_Owner() {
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
		String ownerMobile = request.getParameter("owner-mobile");
		String pass = request.getParameter("pass");
		String drName = request.getParameter("dr-name");
		String licenceNo = request.getParameter("license-no");
		String drMobile = request.getParameter("dr-mobile");
		String carNo = request.getParameter("car-no");
		String seatingCap = request.getParameter("seating-cap");
		String carName = request.getParameter("car-name");
		//("UPDATE user SET username = ?, email = ?,phone_no = ?,password = ?,re_pass = ?");
			try {
				Connection con = Database_Connectivity.getDatabaseConnection();
				PreparedStatement ps=con.prepareStatement("UPDATE car_owner SET owner_name = ?, phone_no = ?, password = ?, driver_name = ?, licance_no = ?, driver_phone = ?, car_no = ?, car_seating_arr = ?, car_model = ? WHERE email = ?");
				ps.setString(1, name);
				//ps.setString(2, email);
				ps.setString(2, ownerMobile);
				ps.setString(3, pass);
				ps.setString(4, drName);
				ps.setString(5, licenceNo);
				ps.setString(6, drMobile);
				ps.setString(7, carNo);
				ps.setString(8, seatingCap);
				ps.setString(9, carName);
				ps.setString(10, email);
				ps.executeUpdate();
				request.getRequestDispatcher("owner_profile.jsp").include(request, response);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}

}
