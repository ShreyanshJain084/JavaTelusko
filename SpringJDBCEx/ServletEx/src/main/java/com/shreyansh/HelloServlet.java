package com.shreyansh;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class HelloServlet extends HttpServlet
{
    //HttpServletRequest request, HttpServletResponse Response are the Objects for the Client Request and the Response
    //HttpServletRequest and HttpServletResponse are the interfaces
    //Service is an important method in Servlets which gets executed whenever you send a request
    public void service(HttpServletRequest request, HttpServletResponse Response) throws IOException {
        System.out.println("In Service...");
        //How to write something on the response:
//        Response.getWriter().println("In Service...");//This will show In Service... on the url:http://localhost:8080/hello
        //But there is another way of doing this:
//        PrintWriter out=Response.getWriter();
//        out.println("In Service...");
        //System.out.println()->it is used to print only on the console
        //But here:out.println("In Service...")->we are getting the Object from the .getWriter() method and therefore it will print on the url
        //We can also change the HTML format of our response:
        Response.setContentType("text/html");
        PrintWriter out=Response.getWriter();
        out.println("<h2><b>In Service...</b></h2>");//This will print:In Service... in bold Style in h2 heading on the url:http://localhost:8080/hello
        //What we are doing here is in the same servlet,we are accepting the request,processing the request,and returning the data,and also here we are returning an HTML page
        //So,we have a concept of MVC where we can separate the view and the logic
        //In HTTP,we have got several methods:GET(to get the data from the server),POST(to send the data to the server),DELETE(to delete the data from the server),PUT(to update the data in the server)
        //Using the browser,we can only send the GET request

        //Now,we can send the data back to the client using our servlets
        //but what sending only the data is boring
        //so we can send the frontend also(html content as above)
        //but if we start adding HTML content inside the JAVA code,it can make the code bulky
        //And that is where the concept of JSP(Jakarta Server Pages) comes in
        //JSP is a view technology
        //In Java,we have different view technologies like:JSP,Thmeleaf,etc.
        //These view technologies are used to create the views that we show to the client
        //JSP is used to create an HTML page where you can put the java code in between
        //Servlet is responsible to accept the request from the client and do the processing and then send the data to the JSP and the JSP will send that data to the client with the HTML page
        //In the same application,we can use the Servlet and the JSP as well
        //And whatever data is fetched from the database,do not keep it in the simple variables,store it in an object
        //And that is where the concept of MVC arises
        //Whenever the client requests a data,the request first reaches to the controller and then the controller gets the data from the database and store in an object(Model) and then sends this model to the View and then this view technology will fetch the data from the Model Object,fill up the entire page and then return the page back to the client
        //And that is how the MVC works
        //To create the Controllers,we use Servlets
        //To create the Views,we use JSP
        //To represent a Model,we use a simple java class(POJO)
        //Tomcat is a server but it is also a Servlet container
        //And that is why we can run servlets in Tomcat
        //but how can we run JSP?
        //So,what happens is that,behind the scene,this JSP page gets converted into Servlet and that is what runs on the Tomcat Server

        //To run the Web Applications,we need a Tomcat or some server,so basically externally,we have to create a server and then we have to run them and put your project inside it
        //Otherwise,we can also use embedded Tomcat server as well
        //SprinBoot has its own embedded Tomcat Server inside the project itself and that means when you run this project,you already have a Tomcat server there and that is why we can run our project packaging as JAR and not as WAR because we have a Tomcat server installed inside our project
        //By default,the Tomcat has the port no:8080
        //Now,we are creating a SprinBootWeb project(which is a new project)
    }
}
