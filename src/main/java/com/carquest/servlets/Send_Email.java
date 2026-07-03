package com.carquest.servlets;

import java.util.Properties;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class Send_Email {
	
	public static void userRegMail(String username, String usermail) {
	    
	    String from = "your_mail";  // GMail user name (just the part before "@gmail.com")
        String pass = "your_app_password"; // GMail password 
        String[] to = { usermail }; // list of recipient email addresses
        String subject = "Your Registration is Confirmed - Welcome to CarQuest";
        String body = "Dear "+username+", \r\n"
        		+ "\r\n"
        		+ "\r\n"
        		+ "We're excited to welcome you to CarQuest. Thank you for choosing us for your car rental needs."
        		+ "\r\n"
        		+ "Your account registration is now complete, and you're all set to explore our wide range of vehicles and start booking your next adventure."
        		+ "\r\n"
        		+ "Log in to your account to begin your car rental journey. If you need any assistance? Reach out to us at your_mail"
        		+ "\r\n"
        		+ "\r\n"
        		+ "Best regards,\r\n"
        		+ "\r\n"
        		+ "Vedant Zope, \r\n"
        		+ "The CarQuest Team";

        Properties props = System.getProperties();
        String host = "smtp.gmail.com";
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.user", from);
        props.put("mail.smtp.password", pass);
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");

		Session session = Session.getInstance(props, new javax.mail.Authenticator(){

			protected PasswordAuthentication getPaswordAuthentication(){
				return new PasswordAuthentication("your_mail","your_app_password");
			}
		});

        //Session session = Session.getDefaultInstance(props);
        MimeMessage message = new MimeMessage(session);

        try {
            message.setFrom(new InternetAddress(from));
            InternetAddress[] toAddress = new InternetAddress[to.length];

            // To get the array of addresses
            for( int i = 0; i < to.length; i++ ) {
                toAddress[i] = new InternetAddress(to[i]);
            }

            for( int i = 0; i < toAddress.length; i++) {
                message.addRecipient(Message.RecipientType.TO, toAddress[i]);
            }

            message.setSubject(subject);
            message.setText(body);
            Transport transport = session.getTransport("smtp");
            transport.connect(host, from, pass);
            transport.sendMessage(message, message.getAllRecipients());
            transport.close();
            System.out.println("mail sent successfully....");

        } catch (Exception e) {
            e.printStackTrace();
        }
        
	}
	
	public static void carOwnerRegMail(String ownername, String ownermail) {
		
	    String from = "your_mail";  // GMail user name (just the part before "@gmail.com")
        String pass = "your_app_password"; // GMail password
        String[] to = { ownermail }; // list of recipient email addresses
        String subject = "Your Registration is Confirmed - Welcome to CarQuest";
        String body = "Dear "+ownername+", \r\n"
        		+ "Welcome to CarQuest Your registration is complete, and you're all set to start listing your cars."
        		+ "\r\n"
        		+ "Log in to your account to begin listing your vehicles. If you have any questions, feel free to contact us at your_mail"
        		+ "\r\n"
        		+ "\r\n"
        		+ "Happy renting!\r\n"
        		+ "Vedant Zope, \r\n"
        		+ "The CarQuest Team";

        Properties props = System.getProperties();
        String host = "smtp.gmail.com";
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.user", from);
        props.put("mail.smtp.password", pass);
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");

		Session session = Session.getInstance(props, new javax.mail.Authenticator(){

			protected PasswordAuthentication getPaswordAuthentication(){
				return new PasswordAuthentication("your_mail","your_app_password");
			}
		});

        //Session session = Session.getDefaultInstance(props);
        MimeMessage message = new MimeMessage(session);

        try {
            message.setFrom(new InternetAddress(from));
            InternetAddress[] toAddress = new InternetAddress[to.length];

            // To get the array of addresses
            for( int i = 0; i < to.length; i++ ) {
                toAddress[i] = new InternetAddress(to[i]);
            }

            for( int i = 0; i < toAddress.length; i++) {
                message.addRecipient(Message.RecipientType.TO, toAddress[i]);
            }

            message.setSubject(subject);
            message.setText(body);
            Transport transport = session.getTransport("smtp");
            transport.connect(host, from, pass);
            transport.sendMessage(message, message.getAllRecipients());
            transport.close();
            System.out.println("mail sent successfully....");

        } catch (Exception e) {
            e.printStackTrace();
        }
	}

	//-----------------------------------------------------------------------
public static void forUserBookingSendMail(String owner_name, String user_name, String user_mail, String owner_mob_no, String car_name, String car_no, String dr_name, String dr_no) {
	    
	    String from = "your_mail";  // GMail user name (just the part before "@gmail.com")
        String pass = "your_app_password"; // GMail password
        String[] to = { user_mail }; // list of recipient email addresses
        String subject = "Ride Booking Confirmation";
        String body = "Dear "+user_name+", \r\n"
        		+ "Your ride has been successfully booked. Below are the details of car and car owner:"
        		+ "\r\n"
        		+ "Car Details:"
        		+ "\r\n"
        		+ "Car Name: "+car_name
        		+ "\r\n"
        		+ "Car Number: "+car_no
        		+ "\r\n"
        		+ "Driver Details:"
        		+ "\r\n"
        		+ "Driver Name: "+dr_name
        		+ "\r\n"
        		+ "Driver Mobile Number: "+dr_no
        		+ "\r\n"
        		+ "Car Owner Details:"
        		+ "\r\n"
        		+ "Owner Name: "+owner_name
        		+ "\r\n"
        		+ "Owner Mobile Number: "+owner_mob_no
        		+ "\r\n"
        		+ "\r\n"
        		+ "Best regards,\r\n"
        		+ "Vedant Zope, \r\n"
        		+ "The CarQuest Team";

        Properties props = System.getProperties();
        String host = "smtp.gmail.com";
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.user", from);
        props.put("mail.smtp.password", pass);
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");

		Session session = Session.getInstance(props, new javax.mail.Authenticator(){

			protected PasswordAuthentication getPaswordAuthentication(){
				return new PasswordAuthentication("your_mail","your_app_password");
			}
		});

        //Session session = Session.getDefaultInstance(props);
        MimeMessage message = new MimeMessage(session);

        try {
            message.setFrom(new InternetAddress(from));
            InternetAddress[] toAddress = new InternetAddress[to.length];

            // To get the array of addresses
            for( int i = 0; i < to.length; i++ ) {
                toAddress[i] = new InternetAddress(to[i]);
            }

            for( int i = 0; i < toAddress.length; i++) {
                message.addRecipient(Message.RecipientType.TO, toAddress[i]);
            }

            message.setSubject(subject);
            message.setText(body);
            Transport transport = session.getTransport("smtp");
            transport.connect(host, from, pass);
            transport.sendMessage(message, message.getAllRecipients());
            transport.close();
            System.out.println("mail sent successfully....");

        } catch (Exception e) {
            e.printStackTrace();
        }
	}

//-----------------------------------------------------------------------
public static void forOwnerBookingSendMail(String owner_name, String user_name, String user_mail, String owner_mail, String user_mob_no, String car_name, String car_no, String pickup_date, String pickup_loc, String drop_loc, String ret_pick_date, String ret_pickup_loc, String ret_drop_loc) {
    
    String from = "your_mail";  // GMail user name (just the part before "@gmail.com")
    String pass = "your_app_password"; // GMail password
    String[] to = { owner_mail }; // list of recipient email addresses
    String subject = "Ride Booking Notification";
    String body = "Dear "+owner_name+", \r\n"
    		+ "We would like to inform you that a ride has been successfully booked for your car. Below are the details:"
    		+ "\r\n"
    		+ "User Name: "+user_name
    		+ "\r\n"
    		+ "User Mobile Number: "+user_mob_no
    		+ "\r\n"
    		+ "Pickup_date: "+pickup_date
    		+ "\r\n"
    		+ "Pickup Location: "+pickup_loc
    		+ "\r\n"
    		+ "Drop Location: "+drop_loc
    		+ "\r\n"
    		+ "Return Journey Details: "
    		+ "\r\n"
    		+ "Return pickup date: "+ret_pick_date
    		+ "\r\n"
    		+ "Return pickup location: "+ret_pickup_loc
    		+ "\r\n"
    		+ "Return drop location: "+ret_drop_loc
    		+ "\r\n"
    		+ "Thank you for your cooperation."
    		+ "\r\n"
    		+ "\r\n"
    		+ "Best regards,\r\n"
    		+ "Vedant Zope, \r\n"
    		+ "The CarQuest Team";

    Properties props = System.getProperties();
    String host = "smtp.gmail.com";
    props.put("mail.smtp.starttls.enable", "true");
    props.put("mail.smtp.host", host);
    props.put("mail.smtp.user", from);
    props.put("mail.smtp.password", pass);
    props.put("mail.smtp.port", "587");
    props.put("mail.smtp.auth", "true");
    props.put("mail.smtp.ssl.protocols", "TLSv1.2");

	Session session = Session.getInstance(props, new javax.mail.Authenticator(){

		protected PasswordAuthentication getPaswordAuthentication(){
			return new PasswordAuthentication("your_mail","your_app_password");
		}
	});

    //Session session = Session.getDefaultInstance(props);
    MimeMessage message = new MimeMessage(session);

    try {
        message.setFrom(new InternetAddress(from));
        InternetAddress[] toAddress = new InternetAddress[to.length];

        // To get the array of addresses
        for( int i = 0; i < to.length; i++ ) {
            toAddress[i] = new InternetAddress(to[i]);
        }

        for( int i = 0; i < toAddress.length; i++) {
            message.addRecipient(Message.RecipientType.TO, toAddress[i]);
        }

        message.setSubject(subject);
        message.setText(body);
        Transport transport = session.getTransport("smtp");
        transport.connect(host, from, pass);
        transport.sendMessage(message, message.getAllRecipients());
        transport.close();
        System.out.println("mail sent successfully....");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
//-----------------------------------------------------------------------
public static void forUserPaymentMail(String owner_name, String user_name, String user_mail, String payment_mode, String amt) {

    String from = "your_mail";  // GMail user name (just the part before "@gmail.com")
    String pass = "your_app_password"; // GMail password
    String[] to = { user_mail }; // list of recipient email addresses
    String subject = " Payment Received for Ride Booking";
    String body = "Dear "+user_name+", \r\n"
    		+ "Payment Detail:"
    		+ "\r\n"
    		+ "Payment to: "+owner_name
    		+ "\r\n"
    		+ "Payment Amount:  "+amt
    		+ "\r\n"
    		+ "Payment mode: "+payment_mode
    		+ "\r\n"
    		+ "\r\n"
    		+ "Best regards,\r\n"
    		+ "Vedant Zope, \r\n"
    		+ "The CarQuest Team";

    Properties props = System.getProperties();
    String host = "smtp.gmail.com";
    props.put("mail.smtp.starttls.enable", "true");
    props.put("mail.smtp.host", host);
    props.put("mail.smtp.user", from);
    props.put("mail.smtp.password", pass);
    props.put("mail.smtp.port", "587");
    props.put("mail.smtp.auth", "true");
    props.put("mail.smtp.ssl.protocols", "TLSv1.2");

	Session session = Session.getInstance(props, new javax.mail.Authenticator(){

		protected PasswordAuthentication getPaswordAuthentication(){
			return new PasswordAuthentication("your_mail","your_app_password");
		}
	});

    //Session session = Session.getDefaultInstance(props);
    MimeMessage message = new MimeMessage(session);

    try {
        message.setFrom(new InternetAddress(from));
        InternetAddress[] toAddress = new InternetAddress[to.length];

        // To get the array of addresses
        for( int i = 0; i < to.length; i++ ) {
            toAddress[i] = new InternetAddress(to[i]);
        }

        for( int i = 0; i < toAddress.length; i++) {
            message.addRecipient(Message.RecipientType.TO, toAddress[i]);
        }

        message.setSubject(subject);
        message.setText(body);
        Transport transport = session.getTransport("smtp");
        transport.connect(host, from, pass);
        transport.sendMessage(message, message.getAllRecipients());
        transport.close();
        System.out.println("mail sent successfully....");

    } catch (Exception e) {
        e.printStackTrace();
    }
}

//-----------------------------------------------------------------------
public static void forOwnerPaymentMail(String owner_name, String user_name, String owner_mail, String payment_mode, String amt) {
	
  String from = "your_mail";  // GMail user name (just the part before "@gmail.com")
  String pass = "your_app_password"; // GMail password
  String[] to = { owner_mail }; // list of recipient email addresses
  String subject = " Payment Received for Ride Booking";
  String body = "Dear "+owner_name+", \r\n"
  		+ "Payment Detail:"
  		+ "\r\n"
  		+ "Payment From: "+user_name
  		+ "\r\n"
  		+ "Payment Amount:  "+amt
  		+ "\r\n"
  		+ "Payment mode: "+payment_mode
  		+ "\r\n"
  		+ "\r\n"
  		+ "Best regards,\r\n"
  		+ "Vedant Zope, \r\n"
  		+ "The CarQuest Team";

  Properties props = System.getProperties();
  String host = "smtp.gmail.com";
  props.put("mail.smtp.starttls.enable", "true");
  props.put("mail.smtp.host", host);
  props.put("mail.smtp.user", from);
  props.put("mail.smtp.password", pass);
  props.put("mail.smtp.port", "587");
  props.put("mail.smtp.auth", "true");
  props.put("mail.smtp.ssl.protocols", "TLSv1.2");

	Session session = Session.getInstance(props, new javax.mail.Authenticator(){

		protected PasswordAuthentication getPaswordAuthentication(){
			return new PasswordAuthentication("your_mail","your_app_password");
		}
	});

  //Session session = Session.getDefaultInstance(props);
  MimeMessage message = new MimeMessage(session);

  try {
      message.setFrom(new InternetAddress(from));
      InternetAddress[] toAddress = new InternetAddress[to.length];

      // To get the array of addresses
      for( int i = 0; i < to.length; i++ ) {
          toAddress[i] = new InternetAddress(to[i]);
      }

      for( int i = 0; i < toAddress.length; i++) {
          message.addRecipient(Message.RecipientType.TO, toAddress[i]);
      }

      message.setSubject(subject);
      message.setText(body);
      Transport transport = session.getTransport("smtp");
      transport.connect(host, from, pass);
      transport.sendMessage(message, message.getAllRecipients());
      transport.close();
      System.out.println("mail sent successfully....");

  } catch (Exception e) {
      e.printStackTrace();
  }
}

	
}
