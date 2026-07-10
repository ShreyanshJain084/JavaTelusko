package com.shreyansh.app;

import com.shreyansh.app.models.Alien;
import com.shreyansh.app.models.Laptop;
import com.shreyansh.app.services.LaptopService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootDemoApplication
{

	public static void main(String[] args)
	{
//		SpringApplication.run(SpringBootDemoApplication.class, args);//SpringApplication.run->activates your spring framework and and it also run the container and it also has a sring container where you can create your objects.Spring is responsible for creating the objects and these objects are called beans.Any object created,managed by Spring is called beans
//		System.out.println("Hello World");

		//--------------------IOC---------------------------------------------------------------------
		//Creating the object manually:
//		Alien a=new Alien();
//		a.code();//coding...

		//How do we create the object using Spring?
		//Since we know that Spring creates the beans and those beans are available inside the IOC container and so we need something to communicate ith that IOC container and for that we need ApplicationContext:
		//SpringApplication.run(SpringBootDemoApplication.class, args);->here run method returns the object of ConfigurableApplication context which extends the ApplicationContext and so we can use this run method to get the Object of the ApplicationContext:
//		ApplicationContext context=SpringApplication.run(SpringBootDemoApplication.class, args);
//		Alien l1=context.getBean(Alien.class);//telling the Spring to get the bean for Alien class
		//This means we are telling the IOC container to return the Object of the Alien class but the Object has not been created yet
		//By default,Spring does not create the Beans for any class because there may be thousands of classes and maybe we do not need to have the beans for all the classes and so we have to specify for which classes do we need Spring to create the beans for us and to specify that we use the Annotation:@Component to specify that whenever Spring is loaded,you have to create the object of this class and store it in the IOC container
//		l1.code();//coding...

//		ApplicationContext context=SpringApplication.run(SpringBootDemoApplication.class, args);
//		Alien l1=context.getBean(Alien.class);
//		Alien l2=context.getBean(Alien.class);
		//Here both l1 and l2 are referring to the same object in the IOC container.

		//--------------------------------DI--------------------------------------------------
		//Now,suppose we have a Laptop object in the Alien class
        //Now,we are getting the bean for the Alien class:
//		ApplicationContext context=SpringApplication.run(SpringBootDemoApplication.class, args);
//		Alien a=context.getBean(Alien.class);
		//Here we are getting the Alien object becuase we have the access to the Spring OC container using ApplicationContext
		//And also we have the Object of the Laptop class as shown below:
//		Laptop l=context.getBean(Laptop.class);
//		l.compile();//Compiling...
		//But inside the Alien class, we are not mentioning anywhere that we want the lap object(Bean) to be created by the Spring Framework
		//And that is where we have to use the Annotation:@Autowired(which basically tells the Spring Framework to go and search for the bean of the Laptop Class inside the IOC container and inject that dependency in the Alien class and this is k/a DI.
//	    a.code();//Compiling...

//		ApplicationContext context=SpringApplication.run(SpringBootDemoApplication.class, args);
//		Alien a1=context.getBean(Alien.class);
//		System.out.println(a1.getAge());
//		a1.code();
		//25
		//Compiling using Desktop...

		//NOTES:
		//Flow of request:
		//When the client sends the request,the request is received at the backend by the controller layer
		//The function of the controller is to receive the request and forward it to the service layer and to receive the processed information/data from the service layer and send it to the client
		//From the Controller,the request is received at the service layer and the service layer is responsible to process this data and for that it needs data
		//So,the data comes from the Repository layer,the repository layer interacts with the database to receive the data from the database,once the data is received by the repository layer,it forwards the data to the service layer.
		//Then the service layer process this data and sends the result to the controller layer and the controller layer sends this data to the client/UI

		//There is one more Objects that is passed between these layers and that Object is called model and these classes(Alien,Computer,Desktop,Laptop) are called models and these are to be stored in a separate package called models
		//And now we will call our Service classes as follows:
//		ApplicationContext context=SpringApplication.run(SpringBootDemoApplication.class, args);
//		LaptopService service=context.getBean(LaptopService.class);
//		Laptop lap=context.getBean(Laptop.class);
//		service.addLaptop(lap);//method called
//		System.out.println(service.isGoodForProgramming());//true

//		ApplicationContext context=SpringApplication.run(SpringBootDemoApplication.class, args);
//		LaptopService service=context.getBean(LaptopService.class);
//		Laptop lap=context.getBean(Laptop.class);
//		service.addLaptop(lap);//saved in DB...
		                       // method called
//		System.out.println(service.isGoodForProgramming());//true

		//-----------------------SPRING JDBC----------------------------------------
		//Now,when we connect our app with the DB in Spring,we used JDBC
		//But there we had to do a lot of steps manually
		//But when we use Spring JDBC,it provides all the libraries needed to coneect with the database and do all the steps by itself
		//Spring JDBC provides you with JDBC Template which helps with:
		//Connecting with the DB
		//Execute the query
		//Process Data
		//Get the output
		//Spring JDBC also provides you with Data Source that helps you to use the same connection with the database everytime
	    //Now,we will create a new PROJECT SpringJDBCEx(See the file in the folder)
	}

}
