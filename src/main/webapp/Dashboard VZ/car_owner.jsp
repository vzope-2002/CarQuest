<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.carquest.servlets.Database_Connectivity" %>
    <%@ page import="java.util.*, java.io.*, java.sql.*" %>
<!doctype html>
<html class="no-js h-100" lang="en">
  <head>
    <meta charset="utf-8">
    <meta http-equiv="x-ua-compatible" content="ie=edge">
    <title>Car Owner Dashboard</title>
    <meta name="description" content="A high-quality &amp; free Bootstrap admin dashboard template pack that comes with lots of templates and components.">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
    <link href="https://use.fontawesome.com/releases/v5.0.6/css/all.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/icon?family=Material+Icons" rel="stylesheet">
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.1.3/css/bootstrap.min.css" integrity="sha384-MCw98/SFnGE8fJT3GXwEOngsV7Zt27NXFoaoApmYm81iuXoPkFOJwJ8ERdknLPMO" crossorigin="anonymous">
    <link rel="stylesheet" id="main-stylesheet" data-version="1.1.0" href="shards-dashboards.1.1.0.css">
    <!-- <link rel="stylesheet" href="styles/extras.1.1.0.min.css"> -->
    <script async defer src="https://buttons.github.io/buttons.js"></script>
  </head>
  <body class="h-100">
    <div class="container-fluid">
      <div class="row">
        <!-- Main Sidebar -->
        <aside class="main-sidebar col-12 col-md-3 col-lg-2 px-0">
          <div class="main-navbar">
            <nav class="navbar align-items-stretch navbar-light bg-white flex-md-nowrap border-bottom p-0">
              <a class="navbar-brand w-100 mr-0" href="#" style="line-height: 25px;">
                <div class="d-table m-auto">
                  
                  <img id="main-logo" class="d-inline-block align-top mr-1" style="max-width: 25px;" src="profile_avatar.jpg" alt="Shards Dashboard">
                  <span class="d-none d-md-inline ml-1">Vedant Zope</span><br>  
                  <span style="font-size: small; margin-left: 30px;">Admin</span>
                </div>
              </a>
              <a class="toggle-sidebar d-sm-inline d-md-none d-lg-none">
                <i class="material-icons">&#xE5C4;</i>
              </a>
            </nav>
          </div>
          <form action="#" class="main-sidebar__search w-100 border-right d-sm-flex d-md-none d-lg-none">
            <div class="input-group input-group-seamless ml-3">
              <div class="input-group-prepend">
                <div class="input-group-text">
                  <i class="fas fa-search"></i>
                </div>
              </div>
              <input class="navbar-search form-control" type="text" placeholder="Search for something..." aria-label="Search"> </div>
          </form>
          <div class="nav-wrapper">
            <ul class="nav flex-column">
              
              <li class="nav-item">
                <a class="nav-link " href="user.jsp">
                  <i class="material-icons">table_chart</i>
                  <span>User</span>
                </a>
              </li>
              <li class="nav-item">
                <a class="nav-link " href="car_owner.jsp">
                  <i class="material-icons">table_chart</i>
                  <span>Car Owner</span>
                </a>
              </li>
              <li class="nav-item">
                <a class="nav-link " href="contact.jsp">
                  <i class="material-icons">table_chart</i>
                  <span>Contact</span>
                </a>
              </li>
              <li class="nav-item">
                <a class="nav-link " href="dashboard_index.html">
                  <i class="bi bi-box-arrow-left"></i>
                  <span>Log Out</span>
                </a>
              </li>
              
            </ul>
          </div>
        </aside>
        <!-- End Main Sidebar -->
         <!-- Default Light Table -->
         <main class="main-content col-lg-10 col-md-9 col-sm-12 p-0 offset-lg-2 offset-md-3">
          <div class="main-navbar sticky-top bg-white">
            <!-- Main Navbar -->
            <nav class="navbar align-items-stretch navbar-light flex-md-nowrap p-0">
              <nav class="nav">
                <a href="#" class="nav-link nav-link-icon toggle-sidebar d-md-inline d-lg-none text-center border-left" data-toggle="collapse" data-target=".header-navbar" aria-expanded="false" aria-controls="header-navbar">
                  <i class="material-icons">&#xE5D2;</i>
                </a>
              </nav>
            </nav>
          </div>
          <!-- / .main-navbar -->
          <div class="main-content-container container-fluid px-4">
            <!-- Page Header -->
            <div class="page-header row no-gutters py-4">
              <div class="col-12 col-sm-4 text-center text-sm-left mb-0">
                <span class="text-uppercase page-subtitle">Overview</span>
                <h3 class="page-title">Car Owner Data</h3>
              </div>
            </div>
        
  <div class="row">
      <div class="col">
        <div class="card card-small mb-4">
          <div class="card-header border-bottom">
            <h6 class="m-0">Data Table</h6>
          </div>
          <div class="card-body p-0 pb-3 text-center">
            <table class="table mb-0">
              <thead class="bg-light">
                <tr>
                  <th scope="col" class="border-0">ID</th>
                  <th scope="col" class="border-0">Owner Name</th>
                  <th scope="col" class="border-0">Owner Email</th>
                  <th scope="col" class="border-0">Owner Phone </th>
                  <th scope="col" class="border-0">Driver Name</th>
                  <th scope="col" class="border-0">License Number</th>
                  <th scope="col" class="border-0">Driver Phone</th>
                  <th scope="col" class="border-0">Car Number</th>
                  <th scope="col" class="border-0">Car Type</th>
                  <th scope="col" class="border-0">Car Model</th>
                  <th scope="col" class="border-0">Authentication</th>
                </tr>
              </thead>
              <tbody>
<%
Connection con= Database_Connectivity.getDatabaseConnection();
String sql="select * from car_owner";
try {
	PreparedStatement ps = con.prepareStatement(sql);		
	ResultSet rs=ps.executeQuery();
	
	while(rs.next()){
%>
                <tr>
                  <td><%= rs.getString(1) %></td>
                  <td><%= rs.getString(2) %></td>
                  <td><%= rs.getString(3) %></td>
                  <td><%= rs.getString(4) %></td>
                  <td><%= rs.getString(6) %></td>
                  <td><%= rs.getString(7) %></td>
                  <td><%= rs.getString(8) %></td>
                  <td><%= rs.getString(9) %></td>
                  <td><%= rs.getString(10) %></td>
                  <td><%= rs.getString(11) %></td>
                </tr>
<%}	
	}catch(Exception e) {
		e.printStackTrace();
		//request.getRequestDispatcher("ownerlogin.html").include(request, response);
	}
%>
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </div>
    <!-- End Default Light Table -->


</main>
      </div>
    </div>
    <script src="https://code.jquery.com/jquery-3.3.1.min.js" integrity="sha256-FgpCb/KJQlLNfOu91ta32o/NMZxltwRo8QtmkMRdAu8=" crossorigin="anonymous"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.14.3/umd/popper.min.js" integrity="sha384-ZMP7rVo3mIykV+2+9J3UJ46jBk0WLaUAdn689aCwoqbBJiSnjAK/l8WvCWPIPm49" crossorigin="anonymous"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.1.3/js/bootstrap.min.js" integrity="sha384-ChfqqxuZUCnJSK3+MXmPNIyE6ZbWh2IMqE241rYiqJxyMiZ6OW/JmZQ5stwEULTy" crossorigin="anonymous"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.7.1/Chart.min.js"></script>
    <script src="https://unpkg.com/shards-ui@latest/dist/js/shards.min.js"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/Sharrre/2.0.1/jquery.sharrre.min.js"></script>
    <!-- <script src="scripts/extras.1.1.0.min.js"></script> -->
    <script src="scripts/shards-dashboards.1.1.0.min.js"></script>
    <!-- <script src="scripts/app/app-blog-overview.1.1.0.js"></script> -->
  </body>
</html>