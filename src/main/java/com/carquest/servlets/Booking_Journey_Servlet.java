package com.carquest.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class Booking_Journey_Servlet
 */
@WebServlet("/Booking_Journey_Servlet")
public class Booking_Journey_Servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Booking_Journey_Servlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		String pickup_location = request.getParameter("pickup-location");
		String drop_location = request.getParameter("drop-location");
		String pickup_date = request.getParameter("pickup-date");
		String re_pickup_location = request.getParameter("re-pickup-location");
		String re_drop_location = request.getParameter("re-drop-location");
		String re_pickup_date = request.getParameter("re-pickup-date");
		
		try {
			PreparedStatement ps;
			Connection con = Database_Connectivity.getDatabaseConnection();
			
			ps = con.prepareStatement("INSERT INTO booking (pickup, drop_location, date, re_pickup, re_drop, re_date) VALUES (?, ?, ?, ?, ?, ?)");
			ps.setString(1, pickup_location);
			ps.setString(2, drop_location);
			ps.setString(3, pickup_date);
			ps.setString(4, re_pickup_location);
			ps.setString(5, re_drop_location);
			ps.setString(6, re_pickup_date);

			ps.execute();

			System.out.println("Record inserted");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		// Retrieve the session object
		   HttpSession session = request.getSession();
		
		String pickup_location = request.getParameter("pickup_location");
		String drop_location = request.getParameter("drop_location");
		String pickup_date = request.getParameter("pick_up_date");
		String first_total_amount = request.getParameter("first_total_amount");
		String re_pickup_location = request.getParameter("re_pick_up_location");
		String re_drop_location = request.getParameter("re_drop_location");
		String re_pickup_date = request.getParameter("re_pick_up_date");
		String second_total_amount = request.getParameter("second_total_amount");
		String ownerName = request.getParameter("ownerName");
		String upiId = request.getParameter("upiId");
		String amount = request.getParameter("amt");
		String mode = request.getParameter("paymentMode");
		String userName = "";
		String ownerMail = "";
		String ownerMob = "";
		String userMob = "";
		String carName = "";
		String carNo = "";
		String drName = "";
		String drNo = "";
		
		
		int userId = 0;
		int ownerId = 0;
		// Get the email from the session
		 String uemail = (String) session.getAttribute("email");

		try {
			PreparedStatement ps;
			ResultSet rs;
			Connection con = Database_Connectivity.getDatabaseConnection();
			
			ps = con.prepareStatement("INSERT INTO booking (pickup, drop_location, date, re_pickup, re_drop, re_date) VALUES (?, ?, ?, ?, ?, ?)");
			ps.setString(1, pickup_location);
			ps.setString(2, drop_location);
			ps.setString(3, pickup_date);
			ps.setString(4, re_pickup_location);
			ps.setString(5, re_drop_location);
			ps.setString(6, re_pickup_date);
			ps.execute();
			
			
			System.out.println("Record inserted");
			
			ps=con.prepareStatement("SELECT * FROM user WHERE  email = ? ");
			ps.setString(1, uemail);
			rs = ps.executeQuery();
			if (rs.next()) {
                userId = rs.getInt("user_id");
                userName = rs.getString("username");
                userMob = rs.getString("phone_no");
                System.out.println("UserId = "+userId);
            }
			
			ps=con.prepareStatement("SELECT * FROM car_owner WHERE  owner_name = ? ");
			ps.setString(1, ownerName);
			rs = ps.executeQuery();
			if (rs.next()) {
				ownerId= rs.getInt("owner_id");
				ownerMail = rs.getString("email");
				ownerMob = rs.getString("phone_no");
				carName = rs.getString("car_model");
				carNo = rs.getString("car_no");
				drName = rs.getString("driver_name");
				drNo = rs.getString("driver_phone");
                System.out.println("OwnerId = "+ownerId);
            }	
			
			ps=con.prepareStatement("INSERT INTO payment (user_id, owner_id, payment_mode, upi_id, amount) VALUES (?, ?, ?, ?, ?)");
			ps.setInt(1, userId);
			ps.setInt(2, ownerId);
			ps.setString(3, mode);
			ps.setString(4, upiId);
			ps.setString(5, amount);
			ps.execute();
			System.out.println("Record Inserted in payment........");
			System.out.println("owner mail "+ownerMail);
			System.out.println("User mail "+uemail);
			
			Send_Email.forOwnerBookingSendMail(ownerName, userName, uemail, ownerMail, userMob, carName, carNo, pickup_date, pickup_location, drop_location, re_pickup_date, re_pickup_location, re_drop_location);
			Send_Email.forUserBookingSendMail(ownerName, userName, uemail, ownerMob, carName, carNo, drName, drNo);
			Send_Email.forOwnerPaymentMail(ownerName, userName, ownerMail, mode, amount);
			Send_Email.forUserPaymentMail(ownerName, userName, uemail, mode, amount);
			
			//response.sendRedirect("index.html");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
