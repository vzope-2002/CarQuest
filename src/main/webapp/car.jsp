<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.sql.*, java.util.*" %>
    <%@ page import="com.carquest.servlets.Database_Connectivity" %>
    
<!DOCTYPE html>
<html>

<head>
  <!-- Basic -->
  <meta charset="utf-8" />
  <meta http-equiv="X-UA-Compatible" content="IE=edge" />
  <!-- Mobile Metas -->
  <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
  <!-- Site Metas -->
  <meta name="keywords" content="" />
  <meta name="description" content="" />
  <meta name="author" content="" />

  <title>Cars</title>

  <!-- slider stylesheet -->
  <link rel="stylesheet" type="text/css" href="https://cdnjs.cloudflare.com/ajax/libs/OwlCarousel2/2.3.4/assets/owl.carousel.min.css" />

  <!-- bootstrap core css -->
  <link rel="stylesheet" type="text/css" href="assets/css/bootstrap.css" />

  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>

  <!-- fonts style -->
  <link href="https://fonts.googleapis.com/css?family=Open+Sans:400,700|Poppins:400,600,700&display=swap" rel="stylesheet">

  <!-- Custom styles for this template -->
  <link href="assets/css/style.css" rel="stylesheet" />
  <!-- responsive style -->
  <link href="assets/css/responsive.css" rel="stylesheet" />
</head>

<body class="sub_page" style="background-image: linear-gradient(15deg, #feeb94 0%, #80d0c7 100%);">
  <div class="hero_area">
    <!-- header section strats -->
    <header class="header_section" style="background-image: linear-gradient(15deg, #13547a 20%, #feeb94 100%);">
      <div class="container-fluid">
        <nav class="navbar navbar-expand-lg custom_nav-container">
          <a class="navbar-brand" href="index.html">
            <img src="assets/images/carquest-logo.png" height="65px" width="95px" style="margin-left: 5%;">
            <span style="margin-left: 5%; font-size: 60px; color: white;">
              CarQuest
            </span>
          </a>
          <div class="navbar-collapse" id="">
            <a href="user-profile.html" style="margin-left: 68%; margin-bottom: 30px;">
              <!-- <img src="assets/images/user-profile.png" height="50px"  width="50px" > -->
              <svg xmlns="http://www.w3.org/2000/svg" width="50px" height="80px" style="margin-left: -10%; margin-top: -20%"  viewBox="0 0 24 24"><g fill="currentColor" fill-rule="evenodd" clip-rule="evenodd"><path d="M16 9a4 4 0 1 1-8 0a4 4 0 0 1 8 0m-2 0a2 2 0 1 1-4 0a2 2 0 0 1 4 0"/><path d="M12 1C5.925 1 1 5.925 1 12s4.925 11 11 11s11-4.925 11-11S18.075 1 12 1M3 12c0 2.09.713 4.014 1.908 5.542A8.986 8.986 0 0 1 12.065 14a8.984 8.984 0 0 1 7.092 3.458A9 9 0 1 0 3 12m9 9a8.963 8.963 0 0 1-5.672-2.012A6.992 6.992 0 0 1 12.065 16a6.991 6.991 0 0 1 5.689 2.92A8.964 8.964 0 0 1 12 21"/></g></svg>
            </a>
            <div class="user_option" style="margin-top: -6%; margin-right: 10%;">
              <a href="user-login.html" style="margin-right: 12%; margin-bottom: 5%; color: rgb(68, 68, 150);">
                <span>Login/Register</span>
              </a>
            </div>
            <div class="custom_menu-btn">
              <button onclick="openNav()">
                <span class="s-1"> </span>
                <span class="s-2"> </span>
                <span class="s-3"> </span>
              </button>
            </div>
            <div id="myNav" class="overlay">
              <div class="overlay-content">
                <a href="index.html">Home</a>
                <a href="about.html">About</a>
                <a href="car.html">Cars</a>
                <a href="contact.html">Contact Us</a>
                <a href="user-login.html">Login/Register</a>
                <li class="nav-item dropdown">
                  <a class="nav-link dropdown-toggle" href="#" id="navbarDarkDropdownMenuLink" role="button" data-bs-toggle="dropdown" aria-expanded="false">
                    Car Owner
                  </a>
                  <ul class="dropdown-menu dropdown-menu-dark clr-plt" aria-labelledby="navbarDarkDropdownMenuLink" style="background-color: transparent;">
                    <li><a class="dropdown-item" href="owner-login.html">Login</a></li>
                    <li><a class="dropdown-item" href="owner-register.html">Register</a></li>
                  </ul>
                </li>
              </div>
            </div>
          </div>
        </nav>
      </div>
    </header>
    <!-- end header section -->
  </div>

  <!-- car section -->

  <section class="car_section layout_padding">
    <div class="container">
      <div class="heading_container">
        <h2>
          Better Way For Find Your Favourite Cars
        </h2>
        
      </div>
      <div class="car_container">
        <div class="box">
          <div class="img-box">
            <img src="assets/images/c-1.png" alt="">
          </div>
          <div class="detail-box">
            <h5>
              Choose Your Car
            </h5>
            <p>
              It is a long established fact that a reader will be distracted by the readable content of a page when
            </p>
            <a href="">
              Read More
            </a>
          </div>
        </div>
        <div class="box">
          <div class="img-box">
            <img src="assets/images/c-2.png" alt="">
          </div>
          <div class="detail-box">
            <h5>
              Get Your Car
            </h5>
            <p>
              It is a long established fact that a reader will be distracted by the readable content of a page when
            </p>
            <a href="">
              Read More
            </a>
          </div>
        </div>
        <div class="box">
          <div class="img-box">
            <img src="assets/images/c-3.png" alt="">
          </div>
          <div class="detail-box">
            <h5>
              Contact Your Dealer
            </h5>
            <p>
              It is a long established fact that a reader will be distracted by the readable content of a page when
            </p>
            <a href="">
              Read More
            </a>
          </div>
        </div>
      </div>
    </div>
  </section>

  <!-- end car section -->


  <!-- best section -->

  <section class="best_section">
    <div class="container">
      <div class="book_now">
        <div class="detail-box">
          <h2>
            Our Best Cars
          </h2>
          <p>
            Ride in style with our best cars.
          </p>
        </div>
        <div class="btn-box">
          <a href="booking.html">
            Book Now
          </a>
        </div>
      </div>
    </div>
  </section>

  <!-- end best section -->

  <!-- rent section -->

  <section class="rent_section layout_padding">
    <div class="container">
      <div class="rent_container">
      
      <% 
                // Establish connection to your database
                Connection conn = null;
                Statement stmt = null;
                ResultSet rs = null;
                try {
               		conn = Database_Connectivity.getDatabaseConnection();
               		
                    stmt = conn.createStatement();
                    String query = "SELECT * FROM car_owner";
                    rs = stmt.executeQuery(query);
                    int rent = 0;
                    
                    // Iterate over the retrieved car data and generate HTML elements
                    while (rs.next()) {
                        String carName = rs.getString("car_model");
                        String carOwnerName = rs.getString("owner_name");
                        String seatingArr = rs.getString("car_seating_arr");
                        
                        int seatingCap = Integer.parseInt(seatingArr);
                        if(seatingCap <= 6 && seatingCap >=4 ) {
                        	rent = 12;
                        }
                        if(seatingCap <= 9 && seatingCap >=7 ) {
                        	rent = 16;
                        }
                        if(seatingCap <= 13 && seatingCap >=10 ) {
                        	rent = 20;
                        }
            %>
      
         <div class="box">
                <div class="detail-box">
                    <!-- Set the owner name, car model, and seating arrangement -->
                    <h4 id="carname">
                     	Model: <%= carName %>
                    </h4>
                    <h5 id="ownername">
                       Owner: <%= carOwnerName %>
                    </h5>
                    <h6 id="seatingcapacity">
                        Seating Capacity: <br><%= seatingArr %> Seater with Driver
                    </h6>
                    <h5>
                    	Rent per KM : <%= rent %>
                    </h5>
                    <div class="price" id="book-btn">
           		 		<a id="book-btn" onclick="ownerInfo('<%= carOwnerName %>', '<%= rent %>')" >
              				Book Now
            			</a>
          			</div>
                </div>
                <!-- Additional styling or functionality can be added here -->
            </div>
        
        <% 
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    // Close resources
                    try { if (rs != null) rs.close(); } catch (SQLException e) { e.printStackTrace(); }
                    try { if (stmt != null) stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
                    try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
                }
            %>
    </div>
    </div>
  </section>


  <!-- end rent section -->

  <!-- footer section -->
  <footer class="container-fluid footer_section">
    <p>
      Copyright &copy; 2024 All Rights Reserved. Design by Vedant Zope
    </p>
  </footer>
  <!-- footer section -->

<script>
	
	
	var bookBtn = document.getElementById("book-btn");
	bookBtn.addEventListener('click', ownerInfo);
	
	
	 function ownerInfo(ownerName, rent) {
		 
	      sessionStorage.setItem('ownerName', ownerName);
	      sessionStorage.setItem('rent', rent.toString());
	      
	     // console.log(sessionStorage);
	      
	   window.location.href = 'booking.html';
	      
	      // You can perform further actions here, such as displaying a modal or sending data to the server
	    }
	
	// document.getElementById("book-btn").addEventListener("click", function(event) {
	   //   event.preventDefault(); // Prevent the default behavior of the anchor tag
	      // Get the previous page URL from the query parameter
	      //var prevPage = new URLSearchParams(window.location.search).get("prevPage");
	      //if (prevPage) {
	        // Navigate back to the previous page
	       // window.location.href = prevPage;
	      //} else {
	        // If the previous page URL is not available, go to the homepage or any default page
	       // window.location.href = "car.jsp";
	     // }
	//    });
	 
</script>

  <script src="assets/js/jquery-3.4.1.min.js"></script>
  <script src="assets/js/bootstrap.js"></script>
  <script src="https://cdnjs.cloudflare.com/ajax/libs/OwlCarousel2/2.3.4/owl.carousel.min.js">
  </script>
  <script src="assets/js/custom.js"></script>

</body>

</html>