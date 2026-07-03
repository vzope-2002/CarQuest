<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.carquest.servlets.Database_Connectivity" %>
    <%@ page import="java.util.*, java.io.*, java.sql.*" %>
<!DOCTYPE html>
<html>
 <head>
        <meta charset="utf-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">

        <meta name="description" content="">
        <meta name="author" content="">

        <title>CarQuest</title>

        <!-- CSS FILES -->        
        <link rel="preconnect" href="https://fonts.googleapis.com">
        
        <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>

        <link href="https://fonts.googleapis.com/css2?family=Montserrat:wght@500;600;700&family=Open+Sans&display=swap" rel="stylesheet">
                        
        <link href="assets/css/bootstrap.min.css" rel="stylesheet">

        <link href="assets/css/bootstrap-icons.css" rel="stylesheet">

        <link href="assets/css/templatemo-topic-listing.css" rel="stylesheet">  
        
        <link rel="stylesheet" href="assets/css/view-profile.css">
<title>Car Owner Profile</title>
    </head>

<body id="top">
<main>

            <nav class="navbar navbar-expand-lg">
                <div class="container">
                    <a class="navbar-brand" href="index.html">
                        <img src="assets/images/carquest-logo.png" alt="" height="60px" width="90px">
                        <span>Car Rental</span>
                    </a>

                    <div class="d-lg-none ms-auto me-4">
                        <a href="#top" class="navbar-icon bi-person smoothscroll"></a>
                    </div>
    
                    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
                        <span class="navbar-toggler-icon"></span>
                    </button>
    
                    <div class="collapse navbar-collapse" id="navbarNav">
                        <ul class="navbar-nav ms-lg-5 me-lg-auto">
                            <li class="nav-item" style="display: none;">
                                <a class="nav-link click-scroll" href="index.html">Home</a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link click-scroll" href="index.html">Home</a>
                            </li>

                            <li class="nav-item">
                                <a class="nav-link click-scroll" href="about.html">About</a>
                            </li>
    
                            <li class="nav-item">
                                <a class="nav-link click-scroll" href="contact.html">Contact</a>
                            </li>

                        </ul>

                        <div class="d-none d-lg-block">
                            <li class="nav-item dropdown" style="list-style-type: none;">
                                <a class="navbar-icon bi" style="margin-right: 50px;"><svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" fill="currentColor" class="bi bi-person-circle" viewBox="0 0 16 16">
                                    <path d="M11 6a3 3 0 1 1-6 0 3 3 0 0 1 6 0"/>
                                    <path fill-rule="evenodd" d="M0 8a8 8 0 1 1 16 0A8 8 0 0 1 0 8m8-7a7 7 0 0 0-5.468 11.37C3.242 11.226 4.805 10 8 10s4.757 1.225 5.468 2.37A7 7 0 0 0 8 1"/>
                                  </svg></a>
                                <ul style="right: 10;" class="dropdown-menu dropdown-menu-dark" aria-labelledby="navbarDarkDropdownMenuLink">
                                  <li><a class="dropdown-item" href="user-login.html">User Login</a></li>
                                  <li><a class="dropdown-item" href="user-profile.html">View Profile</a></li>
                                  <li><a class="dropdown-item" href="owner-register.html">Add Car</a></li>                                                                    
                                </ul>
                            </li>
                        </div>
                    </div>
                </div>
            </nav>

            <!-- end of navbar -->
            <!-- search bar section -->
            <section class="hero-section d-flex justify-content-center align-items-center" style="padding-bottom: 10px; margin-block-end: 50px;" id="section_1">
              <h6 class="text-center">Platform for Your Ease</h6>
            </section>
            
            <!-- end of search bar section -->

<%
String password=null;
Cookie[] cookies = request.getCookies();

            if (cookies != null) {
            	for (Cookie cookie : cookies) {

            		if(cookie.getName().equals("pass")) {
            			password= cookie.getValue();
            			break; 
            		} 
            	 }
            }// end of loop
            
            System.out.println("profile : "+password);
        	System.out.println(password);
        	Connection con= Database_Connectivity.getDatabaseConnection();
        	String sql="select * from car_owner where password = ?";
        	try {
        		PreparedStatement ps = con.prepareStatement(sql);
        		ps.setString(1, password);		
        		ResultSet rs=ps.executeQuery();
        		
        		while(rs.next()){
%>
           
           <div class="container rounded bg-white mt-5">
            <div class="row">
                <div class="col-md-4 border-right">
                    <div class="d-flex flex-column align-items-center text-center p-3 py-5"><img class="rounded-circle mt-5" src="assets/images/user-profile.jpeg" width="90"><span class="font-weight-bold">Your Profile</span><span class="text-black-50">Car Rental</span><span>Bharat</span></div>
                </div>
                <div class="col-md-8">
                    <div class="p-3 py-5">
                        <div class="d-flex justify-content-between align-items-center mb-3">
                            <div class="d-flex flex-row align-items-center back"><i class="fa fa-long-arrow-left mr-1 mb-1"></i>
                                <h6>Edit Profile</h6>
                            </div>
                        </div>
                        <form method="post" action="Update_Owner">
                        <div class="row mt-2">
                            <div class="col-md-6"><input type="text" class="form-control" placeholder="Owner name" name="name" value="<%= rs.getString(2) %>"></div>
                            <div class="col-md-6"><input type="text" class="form-control" placeholder="email" name="email" value="<%= rs.getString(3) %>"></div>
                            
                        </div>
                        <div class="row mt-3">
                            <div class="col-md-6"><input type="text" class="form-control" placeholder="mobile-no" name="owner-mobile"  value="<%= rs.getString(4) %>"></div>
                            <div class="col-md-6"><input type="text" class="form-control" placeholder="Password" name="pass" value="<%= rs.getString(5) %>"></div> 
                            
                        </div>
                        <div class="row mt-3">
                            <div class="col-md-6"><input type="text" class="form-control" placeholder="Driver Name"  name="dr-name" value="<%= rs.getString(6) %>"></div>
                            <div class="col-md-6"><input type="text" class="form-control" placeholder="License Number" name="license-no" value="<%= rs.getString(7) %>"></div> 
                            
                        </div>
                        <div class="row mt-3">
                            <div class="col-md-6"><input type="text" class="form-control" placeholder="Driver Mobile"  name="dr-mobile" value="<%= rs.getString(8) %>"></div>
                            <div class="col-md-6"><input type="text" class="form-control" placeholder="Car Number" name="car-no" value="<%= rs.getString(9) %>"></div>
                        </div>
                        <div class="row mt-3">
                            <div class="col-md-6"><input type="text" class="form-control" placeholder="Seating Capacity"  name="seating-cap" value="<%= rs.getString(10) %>"></div>
                            <div class="col-md-6"><input type="text" class="form-control" placeholder="Car Name" name="car-name" value="<%= rs.getString(11) %>"></div>
                        </div>
                        
                        <div class="mt-5 text-right"><button class="btn btn-primary profile-button" type="submit">Save Profile</button></div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
 <%}
		
		
	}catch(Exception e) {
		e.printStackTrace();
		//request.getRequestDispatcher("ownerlogin.html").include(request, response);
	}
%>
<!-- form end -->   
                                       
            
        </main>

<footer class="site-footer section-padding">
    <div class="container">
        <div class="row">

            <div class="col-lg-3 col-12 mb-4 pb-2">
                <a class="navbar-brand mb-2" href="index.html">
                   <img src="assets/images/sedan.png" alt="">
                    <span></span>
                </a>
            </div>

            <div class="col-lg-3 col-md-4 col-6">
                <h6 class="site-footer-title mb-3">Resources</h6>

                <ul class="site-footer-links">
                    <li class="site-footer-link-item">
                        <a href="index.html" class="site-footer-link">Home</a>
                    </li>


                    <li class="site-footer-link-item">
                        <a href="about.html" class="site-footer-link">About</a>
                    </li>

                    <li class="site-footer-link-item">
                        <a href="contact.html" class="site-footer-link">Contact</a>
                    </li>
                </ul>
            </div>

            <div class="col-lg-3 col-md-4 col-6 mb-4 mb-lg-0">
                <h6 class="site-footer-title mb-3">Information</h6>

                <p class="text-white d-flex mb-1">
                    <a href="tel: 07267-65783" class="site-footer-link">
                        08180 952105
                    </a>
                </p>

                <p class="text-white d-flex">
                    <a href="" class="site-footer-link">
                        CarQuest pvt. ltd
                    </a>
                </p>
            </div>

            <div class="col-lg-3 col-md-4 col-12 mt-4 mt-lg-0 ms-auto">
                <h6 class="site-footer-title mb-3">Copyright</h6>

                <p class="copyright-text mt-lg-5 mt-4">Copyright © 2054. <br>All rights reserved.
                    <br><br>Design: <a rel="nofollow" target="_blank">Vedant</a>
                </p>

            </div>

        </div>
    </div>
</footer>


        <!-- JAVASCRIPT FILES -->
        <script src="assets/js/jquery.min.js"></script>
        <script src="assets/js/bootstrap.bundle.min.js"></script>
        <script src="assets/js/jquery.sticky.js"></script>
        <script src="assets/js/click-scroll.js"></script>
        <script src="assets/js/user-profile-custom.js"></script>


</body>
</html>