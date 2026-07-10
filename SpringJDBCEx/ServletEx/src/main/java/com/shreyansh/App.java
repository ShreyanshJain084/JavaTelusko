package com.shreyansh;

import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws LifecycleException {
        System.out.println( "Hello World!" );
        //If we want to execute a service or if you want to execute a Servlet,you have to send a request
        //from your browser
        //So,send a request to this Tomcat Server on the port:8080
        //When we go to the url:http://localhost:8080/ on the browser,we will get the error:This site can’t be reached
        //This means that the server is not getting called.So,how do we call our server?
        //So,we need to run our Tomcat Server as below:
//        Tomcat tomcat=new Tomcat();
//        tomcat.start();//start the server
//        tomcat.getServer().await();//asking the Tomcat server to keep running,we will send the request later
        //Even after doing that it is not able to handle the request
        //Our server(Tomcat) is running but it is not able to handle the request
        //This is because Tomcat does not know when to call this Servlet
        //When we have a website,then it has multiple pages and to access a page,we need to put that in the url like:http://localhost:8080/hello
        //and that is why we need to map the url to our servlet
        //In this application,we our using an embedded Tomcat
        //But if we are using an external Tomcat,we can do more configurations.
        //for doing the configurations,we used to use XML
        //So,the file name is Web.xml,in this we do the mapping,we specify the url and the servlet:url->servlet
        //Hey,Tomcat whenever someone requests for this url,execute this servlet and we could mention multiple servlets in that file
        //But we can also use the Annotation:@WebServlet("/hello")(on the top of our Servlet class) but it works when we are using the external Tomcat
        //But since here we are using the embedded Tomcat,we have to do the configurations ourself here:
        Tomcat tomcat=new Tomcat();
        tomcat.setPort(8080);
        tomcat.getConnector(); // <-- forces creation of the default HTTP connector on port 8080
        Context context=tomcat.addContext("",null);//The first parameter is the application name(context to the application) and since we are using the same application,we will leave it in "",and the second parameter is for the directory name and since we do not want to create a separate directory,we are keeping it null
        Tomcat.addServlet(context,"h1",new HelloServlet());//(context,name of the Servlet,an object of the Servlet class)
        context.addServletMappingDecoded("/hello","h1");//(url,name of the Servlet)

        tomcat.start();
        tomcat.getServer().await();
        //We can also set the port no of our Tomcat Server:
        //tomcat.setPort(8081);
        //Now,when we are running the above code,we are seeing a blank page on the url:http://localhost:8080/hello and we are not seeing:In Service... on this url
        //This is not because the Servlet is not running or the service method is not called
        //It is because we are sending an empty response to the client,we are not writing anything on the blank paper(response Object)
        //See the service method in the HelloServlet.java file
    }

}
