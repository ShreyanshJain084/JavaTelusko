package com.shreyansh.SpringBootWebEx1;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

//We can have multiple controllers for different requests
//And now to specift that this class has a special meaning or to interact to the Spring framework by specifying a special meaning,we have to use the Annotation here:
@Controller//with the help of this Annotation,this controller will get converted into the Servlet and that is run on the Tomcat Server and while using the Sprin/SpringBoot,we as a developer,do not have to create the Servlets by ourself
public class HomeController
{
    //When the Spring framework calls the controller,and since we are saying that this class is a controller,whatever we return in this method,should be the name of a View page
    //So,when you run this project,when we send the request to the homepage,this controller is getting called,and it should return a view named "index.jsp",so search for index.jsp in the project and call it
//    public String Home()
//    {
//        System.out.println("Home Method Called...");
//       return "index.jsp";
//    }
    //But even when we run the above code and when we send the request for the homepage,how exactly would spring know this home method should be called for what request? because on the browser,we can send different requests/different urls
    //And that means the url is very important and so every url needs to match with a method
    //And to do the Mapping,we have to use the Annotation:
//    @RequestMapping("/")
//    public String Home()
//    {
//        System.out.println("Home Method Called...");
//        return "index.jsp";
//    }
    //But even after using the above Annotation,we are not getting the desired output on the homepage url and instead it is giving me the downloadable index.jsp file
    //And the reason it is not working the way we wanted is that by default SpringBoot does not support JSP pages and that is why we have to convert this JSP page into the Servlet and for that we have to add one more dependency named Tomcat Jasper
//    @RequestMapping("/")
//    public String Home()
//    {
//        System.out.println("Home Method Called...");
//        return "index.jsp";
//    }

    //Now,we have got the page from the controller but how do we send the data to the controller?:
    //Sending the data to the controller:
    //We are making changes in the index.jsp file and we are creating a form in that file to add two numbers
    //We have also added a style.css file for this index.jsp file
//    @RequestMapping("/")
//    public String Home()
//    {
//        System.out.println("Home Method Called...");
//        return "index.jsp";
//    }
    //Spring allows to have multiple urls requests mapped in one particular controller that means we do not have to create a separate controller for each different url
//    @RequestMapping("add")
//    public String add()
//    {
//        System.out.println("In add method...");
//        return "result.jsp";
//    }
    //But who is doing all these mappings?
    //If we go back to the servlets,we have to do the mapping in the XML file,we are not doing any mapping here,so who is calling it?
    //So,there is DispatcherServlet who is responsible for mapping all these requests and its job is to find the view page also
    //And also,we need to accept the variables which are sent by the user(client) through the url
    //The variables sent by the client through the url are stored in the Requst Object.
    //And for doing that,we have two ways:1)Servlet way 2)Spring way
//    //Here,we are using the Servlet way:
//    @RequestMapping("add")
//    public String add(HttpServletRequest request, HttpSession session)
//    {
//        int num1=Integer.parseInt(request.getParameter("num1"));//getParameter()->it is used to fetch the values from the Request Object sent by the client
//        int num2 =Integer.parseInt(request.getParameter("num2"));
//        int result=num1+num2;
//        System.out.println(result);
//        System.out.println("In add method...");
//        //To pass this result to the view page,we have to put the data in the session object
//        //In Servlets,we have a concept of session
//        //If the user is accessing multiple pages,we want to maintain the data between multiple pages and this is done by using session
//        session.setAttribute("result",result);
//        //but how do we get this variable in the result.jsp?
//        //In result.jsp,write the following line:
////        <h2>Result is: <%session.getAttribute("result")%></h2>
//        //In any jsp file,if we want to write the jave code,then it can be written like this:<%java code%>
//        //JSP gives you the session,request by default,so we can use session,request directly in the JSP files
//        return "result.jsp";

//Here,we are using the Spring way:
//Here we have to use the @RequestParam Annotation in the method:
//In the RequestParam Annotation,we need to pass the parameter name which the client has passed in the url
//And if we are passing with the same name as that of the url variables,then no need to use the Annotation which is shown below:
//@RequestMapping("add")
//public String add(int num1,int num2, HttpSession session)->this will also work w/o using the Annotation
//@RequestMapping("add")
//public String add(@RequestParam("num1") int num1,@RequestParam("num2") int num2, HttpSession session)
//{
//    int result=num1+num2;
//    System.out.println(result);
//    System.out.println("In add method...");
//    session.setAttribute("result",result);
//    return "result.jsp";
//}

//Using the Model Object instead of HttpSession:
//@RequestMapping("add")
//public String add(@RequestParam("num1") int num1, @RequestParam("num2") int num2, Model model)
//{
//    //If we want to pass the data between the Controller and the JSP,we have to use the Model which is an interface
//    int result=num1+num2;
//    System.out.println(result);
//    System.out.println("In add method...");
//    model.addAttribute("result",result);
//    return "result.jsp";
//
//}


    //What if I want to return only the view name and not its extension? How do we do that?
    //We have moved all the jsp files to a separate directory named views inside the webapp directory.
    //And also,we have removed the extension as can be seen below:
//    @RequestMapping("/")
//    public String Home()
//    {
//        System.out.println("Home Method Called...");
//        return "index";
//    }
//    @RequestMapping("add")
//    public String add(@RequestParam("num1") int num1, @RequestParam("num2") int num2, Model model)
//    {
//        int result=num1+num2;
//        System.out.println(result);
//        System.out.println("In add method...");
//        model.addAttribute("result",result);
//        return "result";
//    }
    //There is a component of the Spring k/a viewResolver which helps to map the String that we return in the method to the view name that has to be returned
    //ViewResolver has no idea where is this file and what is its extension
    //So,we talk to the view Resolver by saying where you will find it and what is its extension and we can do that with the help of a property file and that file is the application.properties file where we can define our properties
    //See the application.properties file:in this file,we have added two properties:prefix and suffix

    //MODEL AND VIEW:
    //What if we can pass the data and the view together?
    //For that purpose,we are using ModelAndView:

//    @RequestMapping("/")
//    public String Home()
//    {
//        System.out.println("Home Method Called...");
//        return "index";
//    }
//    @RequestMapping("add")
//    public ModelAndView add(@RequestParam("num1") int num1, @RequestParam("num2") int num2, ModelAndView mv)
//    {
//        int result=num1+num2;
//        mv.addObject("result",result);
//        mv.setViewName("result");
//        return mv;
//    }

    //ModelAttribute:
    //Need of ModelAttribute:
    //I want to send a data regarding an entity from the homepage and then I want to accept that data as an Object on the server side
    //For doing that,suppose we have an entity alien which has aid and aname(see in the index.jsp file)
    //And now we will add a Controller in HomeController:

//@RequestMapping("/")
//public String Home()
//{
//    System.out.println("Home Method Called...");
//    return "index";
//}
//    @RequestMapping("addAlien")
//    public ModelAndView add(@RequestParam("aid") int aid, @RequestParam("aname") String aname, ModelAndView mv)
//    {
//        Alien a=new Alien();
//        a.setAid(aid);
//        a.setAname(aname);
//        mv.addObject("alien",a);
//        mv.setViewName("result");
//        //And now we will make changes in the result.jsp file:We are returning the Alien Object(see the result.jsp file)
//        return mv;
//    }
    //Here, we are using @RequestParam to get the url variables right,but what if we have thousands of url variables
    //In that case,we have to use ModelAttribute:

//@RequestMapping("/")
//    public String Home()
//    {
//        System.out.println("Home Method Called...");
//        return "index";
//    }
//    @RequestMapping("addAlien")
//    public String add(@ModelAttribute("alien1") Alien a, ModelAndView mv)//From the form,when the data is coming,it will directly assign to the Alien Object,so basically I want Spring to create this Object and then assign those two values which is coming from the browser/request and to achieve that we have to use the Annotation: @ModelAttribute
//    {
//        //and by using the Annotation:@ModelAttribute,the ModelAndView Object also becomes optional
////        Alien a=new Alien();
////        a.setAid(aid);
////        a.setAname(aname);
//
//        //These two lines of code becomes optional
////        mv.addObject("alien",a);
////        mv.setViewName("result");
//
//        return "result";
//    }


//We can also have different name as well but this name should be same as that in the view page i.e.${alien1} in the result.jsp file:
//@RequestMapping("/")
//public String Home()
//{
//    System.out.println("Home Method Called...");
//    return "index";
//}
//    @RequestMapping("addAlien")
//    public String add(@ModelAttribute("alien1") Alien a, ModelAndView mv)//From the form,when the data is coming,it will directly assign to the Alien Object,so basically I want Spring to create this Object and then assign those two values which is coming from the browser/request and to achieve that we have to use the Annotation: @ModelAttribute
//    {
//        //and by using the Annotation:@ModelAttribute,the ModelAndView Object also becomes optional
////        Alien a=new Alien();
////        a.setAid(aid);
////        a.setAname(aname);
//
//        //These two lines of code becomes optional
////        mv.addObject("alien",a);
////        mv.setViewName("result");
//
//        return "result";
//    }

//And if you want to have the same name,then it is not necessary to use the Annotation @ModelAttribute:
//@RequestMapping("/")
//public String Home()
//{
//    System.out.println("Home Method Called...");
//    return "index";
//}
//    @RequestMapping("addAlien")
//    public String add(Alien alien, ModelAndView mv)
//    {
//        return "result";
//    }

    //Use of the Annotation:@ModelAttribute at the top of the method:
    //Suppose we have to show a message : Welcome to the course world on the result page
    //where the value of the result variable is coming from the user
    //In that case,we can write the following code in result.jsp file(see the result.jsp file):
    //<p>Welcome to the ${course} world<p>
    //And now to get the value of the course variable,we can have a separate controller as shown below:
    @ModelAttribute("course")
public String courseName()
    {
        return "JAVA";
    }
    @RequestMapping("/")
public String Home()
{
    System.out.println("Home Method Called...");
    return "index";
}
    @RequestMapping("addAlien")
    public String addAlien(Alien alien)
    {
        return "result";
    }

    //JSP pages are converted to the HTML pages and this is done by TOMCAT server
    //We can also use Thymeleaf instead of JSP
    //We do not even have to use the .jsp extension
    //Thymeleaf is supported by the Spring
    //In Thmeleaf,we can write our own HTML pages and we can create our own placeholders to have the dynamic data that can be filled from the Spring i.e.From the backend Java code
    //To use Thmeleaf,we do not have to use the .jsp extension and also we do not have to set the properties in the application.properties file which we did for jsp
    //To use Thmeleaf,add the .html extension to all our view pages and add the Thmeleaf support in our project and for doing that we have to add a dependency for thymeleaf and remove the jasper dependency which we have added earlier
    //But the Spring will search for the views pages not in the webapp directory,but it will search for them in the template directory
    //So,we have to create a new sub-directory named template in the resources directory
    //and also remove the topmost line(<%@page language="java" %>) in all the html pages becuase these are not anymore jave pages but these are now HTML pages
    //We have to add the Thymeleaf support in the HTML pages(<html xmlns:th="http://www.thymelleaf.org">)
    //And we have to write the code in the HTML pages like this:
//    <p th:text="${alien}">${alien}</p>
//    <p th:text=" 'Welcome to the '+${course}+' World'">Greeting</p>

    //--------------------------------SPRING MVC--------------------------------------------------
    //So far,we have been learning to create s SpringBootMVC Project
    //but now we will create a Spring MVC Project and for that we have to do a lot of configurations
    //Spring has a component of SpringMVC that is what we are going to use
    //Also,while learning SpringBootMVC,we were using embedded TOMCAT server but now we ill be using the External TOMCAT server
    //and the community version of Intellij doesn't suppost the external servers
    //So,now we will be using Eclipse IDE
    //----------------------------------------GO TO ECLIPSE IDE----------------------------------------

}
