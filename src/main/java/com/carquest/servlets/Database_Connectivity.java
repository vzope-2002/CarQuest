package com.carquest.servlets;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database_Connectivity {
	
	public static Connection getDatabaseConnection() {
	
		Connection con = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			//System.out.println("Driver Found");
			String url="jdbc:mysql://localhost:3306/car rental db";
			con = DriverManager.getConnection(url,"your_username","your_password");
			//System.out.println("Connected...");
			
		} catch (ClassNotFoundException | SQLException e) {
			
			return null;
		}
		
		return con;
		
		
	}

}
