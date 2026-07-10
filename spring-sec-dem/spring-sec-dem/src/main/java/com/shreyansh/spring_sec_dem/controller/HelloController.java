package com.shreyansh.spring_sec_dem.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController
{
    //Here,we have created a Controller:
//    @GetMapping("hello")
//    public String greet()
//    {
//        return "Hello World";
//    }
    //Now,we want that people should login to get access to get this page
    //And to do that we have to implement the Spring Security here
    //And for that we have to create a login form here and we also have to encrypt the password
    //Now,we will add Spring Security dependency here
    //And as we do that we can see that when we are trying to go to the url:http://localhost:8080/hello
    //we are getting a default login form
    //So,the Spring Security dependency provides a default login,logout page and the default username is user and the password is logged in the console and it changes everytime we restart the server
    //Actually,what is happening behind the scene is that before the request goes to the Front Controller(Dispatcher Servlet),the request goes to the Security Layer(SEE THE SCREENSHOT) and this layer has multiple filters which verify that should we send this request to the next path
    //So,basically when we try to login using a username and the password,the Spring Security layer authenticates and authorizes the request and if authorized then the request goes to the Servlet Container and the execution happens over there
    //So,there is a concept of Filter Chain like for e.g->Client(Sends the request)  -----> Servlet Container ----->filter1(for e.g.:validates the input)->filter 2(for e.g.:checks the location of the client->filter n------->Servlet(actual computation happens over here)
    //SEE THE SCREENSHOT
    //As we can see that there are multiple filters between the Servlet Container and the Servlet,similarly there are also several filters betwenn the Client and the Dispatcher Servlet and in these filters only,the Spring Security is applied
    //Now,when we login once,we can visit all the urls within our website without even logging in again
    //And this happens because everytime we login,Spring Security(SS) creates a session for you and this session is stored in the cookie and untill this session/cookie is deleted or untill we logged out
    //Everytime we do login,a different session is created each time
    //So, how do we get hold on this session?we can do that getting HttpServletRequst and this is because it has a method called getSession()(as shown below) since Spring uses Servlet behind the scenes:
//    @GetMapping("hello")
//    public String greet(HttpServletRequest request)
//    {
//        return "Hello World"+request.getSession().getId();
//    }
//    @GetMapping("about")
//    public String about(HttpServletRequest request)
//    {
//        return "Shreyansh's kingdom"+request.getSession().getId();
//    }

    //Now,we will be configuring our own username and our own password and for that we have to set a property in the application.properties file
    //But there are some issues with this type of configuration:
    //1)we are hardcoding our username and the password
    //2)we are not encrypting the password
    //3)we are creating only one username and the password for the entire application and also we are not saving them somewhere
    //Also,how we can login from the REST APIs(like from the POSTMAN or the React client)?
    //So far,we have been logging in using the Form login
    //Now,we will be logging in using the basic authentication using the POSTMAN:
    //Now,when we hit the url:http://localhost:8080/jobPosts in the POSTMAN,we will get the error:401 Unauthorized
    //And for that go to the Authentication tab in the POSTMAN and enter the username and the password
    //Now,suppose we are logged-in and now the session Id created is stored in the cookie and is saved in the browser
    //So,we want that whenever we are logged in the session Id is stored in the cookie and we do not need to login again when we visit the same website again because the session id is already there
    //But there is one problem there:CSRF(Cross-Site Request Forgery):
    //What is Cross Site Request Forgery?
    //
    //2:44 PM
    //Cross-Site Request Forgery (CSRF) is an attack where a malicious website tricks your browser into making an unwanted request to another site where you're already logged in.
    //
    //Simple Real-Life Example:
    //
    //You log in to your bank website (mybank.com) — session cookie is stored in browser
    //Without logging out, you visit a malicious website (evil.com)
    //evil.com has a hidden form like this:
    //html
    //<!-- Hidden on evil.com -->
    //<form action="https://mybank.com/transfer" method="POST">
    //    <input type="hidden" name="amount" value="10000"/>
    //    <input type="hidden" name="to" value="hacker_account"/>
    //</form>
    //<script>document.forms[0].submit()</script> <!-- Auto submits! -->
    //Your browser automatically sends your bank's session cookie with this request
    //The bank sees a valid session → transfers money thinking it's you ✅ (for the hacker)
    //Why does this work?
    //Because browsers automatically attach cookies to every request made to a domain, regardless of where the request originated from.

    //So,one of the ways to get rid off this problem is to get a token with every request so the next time,we send the request we have to send the token as well
    //So by default, Spring Security will implement the CSRF for your put, delete and update and others but not for get

    //Now,we will see how does CSRF work?
    //So to do that we are going to create a Student Controller and a Student class
    //Now,when we are hitting the url:http://localhost:8080/students ,we are not getting the error and everything is working fine as expected and we are getting our data on the browser and on the POSTMAN as well
    //Now,when we are trying to hit the url:http://localhost:8080/students on the POSTMAN,we are getting the error:401 Unauthorized-The request is unauthenticated.
    //This is because we are not sending the CSRF token with our request.
    //So,if we want our Post request to work then we just need to send the CSRF token with the value
    //And to do that we have to get the CSRF token from our website
    //But where we have to send the csrf token? we have to send in the Header tab in the POSTMAN but we do not have the value for the session?
    //How do we get the token value?
    //So basically,when you send a request,your HttpServletRequest object,this particular object does not just have your session ID,it also has the token.
    //And to get the token value->we are creating a new Controller in the Student Controller:
    //And now firstly we have to hit this particular url("csrf-token") in the POSTMAN to get the token id and then hit the url:@PostMapping("students")
    //And this will make us able to send the UPDATE,PUT,DELETE requests
    //Now,one way is above i.e. by implementing the CSRF Tokens and by this way we can prevent the malicious website from getting the access to our website
    //The other way is by not allowing the malicious website to even access our own website
    //And this can be done by mentioning a property in application.properties file
    //There are two types of REST APIs->1)Stateful(in this we maintain the session and that is why everytime we login and for the subsequent requests,it uses the same session Id 2)Stateless(In this,we do not have to even use the CSRF token because in stateless,we have to send the request with the username and the password everytime and so we don't have to maintain the session and hence we do not even need CSRF)
    //Now,we will make it Stateless and disable the CSRF token
    //And for that we have to use our own configuration of the Spring Security and so we are creating a new class:SecurityConfig in the config package
    //AAGE K NOTES SecurityConfig MEIN H

    //NOTES:
    //Q.That means evil.com is able to read the sessionId from the browser but it is not able to read the
    //cookies or the HTML content from the browser
    //Am I correct?
    //ANS
    //Not exactly! Let me clarify this common misconception:
    //evil.com CANNOT read the session cookie either!
    //The Same Origin Policy blocks evil.com from reading any cookies that belong to mybank.com.
    //Then how does the CSRF attack work?
    //The key distinction is:
    //Action	evil.com can do it?
    //Read mybank.com cookies	❌ No
    //Send mybank.com cookies automatically	✅ Yes
    //The browser automatically attaches mybank.com's cookies to every request going to mybank.com — even if that request was triggered from evil.com.
    //So evil.com:
    //Can trigger a request to mybank.com ✅
    //Browser auto-attaches the session cookie to that request ✅
    //But evil.com never actually sees/reads that cookie ❌
    //Simple Analogy:
    //Think of it like this:
    //evil.com can throw a letter into mybank.com's mailbox with your ID card attached (browser does this automatically), but evil.com never got to read your ID card — it just knew your ID would be attached automatically.
    //So the correct statement is:
    //evil.com cannot READ the session cookie ❌
    //evil.com exploits the fact that the browser automatically SENDS it ✅
    //evil.com cannot READ the CSRF token (from cookie or HTML) ❌ → that's why CSRF token stops the attack

    //----------------------VERY VERY IMPORTANT NOTES--------------------------------------------
    //https://claude.ai/share/910ff6ba-3086-4da6-82b3-89999796b37d (READ THE COMPLETE CHAT)




    //---------------------------------------IMPLEMENTING JWT---------------------------------------------------
    @GetMapping("hello")
    public String greet(HttpServletRequest request)
    {
        return "Hello World";
    }
    @GetMapping("about")
    public String about(HttpServletRequest request)
    {
        return "Shreyansh's kingdom"+request.getSession().getId();
    }
}