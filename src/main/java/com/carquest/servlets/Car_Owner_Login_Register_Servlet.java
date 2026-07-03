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

/**
 * Servlet implementation class Car_Owner_Servlet
 */
@WebServlet("/Car_Owner_Login_Register_Servlet")
public class Car_Owner_Login_Register_Servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Car_Owner_Login_Register_Servlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
    PreparedStatement ps;
	private void registerOwner(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		
		String name = request.getParameter("owner-fullname");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String owner_mobile = request.getParameter("owner-mobile");
		String driver_name = request.getParameter("driver-fullname");
		String license_number = request.getParameter("license-no");
		String driver_mobile = request.getParameter("driver-mob-no");
		String car_number = request.getParameter("car-no");
		String car_type = request.getParameter("car-type");
		String car_model = request.getParameter("car-model");
		
		try {
			Connection con = Database_Connectivity.getDatabaseConnection();
			
			ps = con.prepareStatement("INSERT INTO car_owner (owner_name, email, phone_no, password, driver_name, licance_no, driver_phone, car_no, car_seating_arr, car_model) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setString(3, owner_mobile);
			ps.setString(4, password);
			ps.setString(5, driver_name);
			ps.setString(6, license_number);
			ps.setString(7, driver_mobile);
			ps.setString(8, car_number);
			ps.setString(9, car_type);
			ps.setString(10, car_model);

			ps.execute();
			con.close();
			ps.close();

			try { 
				Send_Email.carOwnerRegMail(name, email); 
				} catch (Exception e) {
					//TODO Auto-generated catch block e.printStackTrace(); 
					}

			
			response.sendRedirect("index.html");
			
			//System.out.println("Record inserted");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
    
	private void loginOwner(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		
		PrintWriter out = response.getWriter();
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		try {
			Connection con = Database_Connectivity.getDatabaseConnection();
			ps=con.prepareStatement("SELECT * FROM car_owner WHERE email = ? AND password = ?");
			ps.setString(1, email);
			ps.setString(2, password);
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
                // User authenticated, redirect to success page
				Cookie ckwho = new Cookie("who","owner");
				Cookie ckpass = new Cookie("pass",password);
				System.out.println(ckpass.getValue());
				System.out.println(ckwho.getValue());
				ckwho.setPath("/");
				ckpass.setPath("/");
				response.addCookie(ckwho);
				response.addCookie(ckpass);
                request.getRequestDispatcher("owner-profile.jsp").include(request, response);
            } else {
                // User not found, redirect to login page
                out.println("<html><body><script>alert('Invalid User ! ')</script</body></html>");
                request.getRequestDispatcher("owner-login.html").include(request, response);
            }
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// response.getWriter().append("Served at: ").append(request.getContextPath());
		
		String action = request.getParameter("action");
		System.out.println(action);
		if(action==null) {
			System.out.println("Error");
		}else {
			System.out.println("Proceed...");
		}
		
		switch(action) {
		case"register":
			registerOwner(request, response);
			break;
		case"login":
			loginOwner(request, response);
			break;
		default:
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			break;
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
