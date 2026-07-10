package com.shreyansh.SpringBootWebEx1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootWebEx1Application {

	//CREATING SPRINGBOOT WEB PROJECT:
	public static void main(String[] args)
	{
		SpringApplication.run(SpringBootWebEx1Application.class, args);
		//When we are running this application,we are seeing this error:
//		Whitelabel Error Page
//		This application has no explicit mapping for /error, so you are seeing this as a fallback.

//			Sun Jun 21 15:26:14 IST 2026
//		There was an unexpected error (type=Not Found, status=404).

		//And this error means yet we have not created the homepage but our client wants the homepage from the server.
		//So,now we will create our homepgae i.e. view using JSP and for that we are creating a new file:index.jsp in the webapp folder
	    //See the index.jsp file
		//Now,run the code again
		//And again we can see that we are getting the same error and this is because the request for the homepage is going to the controller and there is no controller in our application
		//The controller is responsible to accept the request and get the homepage view and not the client is responsible
		//The controller is responsible to call the index.jsp file
		//So,now we are creating the Controller:
	}

}
