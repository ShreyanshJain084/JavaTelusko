package com.shreyansh.spring_boot_rest;

import com.shreyansh.spring_boot_rest.models.JobPost;
import com.shreyansh.spring_boot_rest.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//Now,when we are running this project,we will get the error:Check for your ViewResolver Setup,but hy it is going to the view REsolver?
//We are not using the JSP here
//This is happening because ,by default,when we areusing the @Controller Annotation,it thinks that we are returning a View name
//but we need to tell the SpringBoot that we are returning the data,treat this data as a JSON data
//And this can be done with the help of an Annotation:@ResponseBody(saying hey,whatever I am sending it is a body
@RestController
@CrossOrigin(origins="http://localhost:3000")
public class JobRestController
{
    @Autowired
    private JobService service;
    @GetMapping("jobPosts")
//    @ResponseBody//Also,if we know that all the methods are here for REST,instead of using @ResponseBody,we can also use @RestController at the top of the class
    public List<JobPost> getAllJobs()
    {
        return service.getAllJobs();
    }
    //Now,so far,in the frontend(react code on VSCode),we are getting the data from the mock server(which we have created in VSCode)
    //but now we want that the frontend should fetch the data from this server that we have created on the port no:8080
    //and for doing that we have to mention the url:http://localhost:8080/jobPosts in the frontend part(in the Components folder->Search.jsx file->fetch initialPosts)
    //And after doing that,if we run the url:http://localhost:3000,then we will get the error and this is because of CORS(google it) as both the frontend and the backend have different origins
    //And to solve this,we have to use @CrossOrigin(origins="http://localhost:3000") on the top of this class to allow the requests from this particular url

    //So far,we have been getting the data about all job posts,but what if I need the data regarding a particular jobpostId?
    //How are we going to do that?
    //So,suppose from the frontend,the client sends the request:http://localhost:8080/jobPost/3,so the backend should be able to fetch the data with the jobPostId=3 right?
    //And to do that we have to define a controller here:
    @GetMapping("jobPost/{postId}")//{}->to get the data dynamically(not hardcoded)
    public JobPost getJob(@PathVariable("postId") int postId)//In the url,whatever value we are sending,we are accepting that in this particular postId variable but we have to use an Annotation here:@PathVariable->it tells to check the url for the value of this particular variable(postId) and if there are more than 1 path variables,then we can also mention the name of the path variable that needs to be searched in the url
    {
       return service.getJob(postId);
    }

    //So far,we are talking about only fetching the data but how to send the data from the client to the server?
    //And for that we have to create a controller:
//    @PostMapping("jobPost")
//    public void addJob(@RequestBody JobPost job)//@RequestBody Annotation is used to bind the JSON data from the client to this job variable.Basically,it is used to accept the data as a server from the client
//    {
//        service.addJob(job);
//    }
    //We can also send the Object:
    @PostMapping("jobPost")
    public JobPost addJob(@RequestBody JobPost job)//@RequestBody Annotation is used to bind the JSON data from the client to this job variable.Basically,it is used to accept the data as a server from the client
    {
        service.addJob(job);
        return service.getJob(job.getPostId());
    }

    //Now,we will write the controller to update the data:
    @PutMapping("jobPost")
    public JobPost updateJob(@RequestBody JobPost job)
    {
        service.updateJob(job);
        return service.getJob(job.getPostId());
    }
    //And now we will delete the data:
    @DeleteMapping("jobPost/{postId}")
    public String deleteJob(@PathVariable("postId") int postId)
    {
        service.deleteJob(postId);
        return "DELETED";
    }

    //CONTENT NEGOTIATION:
    //Now,So far,we have been sending and receiving the data in the JSON format,but how to get the data in the XML format?
    //We will go to the headers tab in the Postman and set:key->Accept value->application/atom+xml
    //And now we will send the request
    //And when we are sending the request,we are getting an error:406 Not Acceptable
    //This is becuase nowhere we have mentioned in our backend that we are wanting the data in the xml format
    //Basically,in this method(public List<JobPost> getAllJobs()),we are returning the List of JobPosts but in the frontend we are getting it as JSON data
    //So,who is converting these Objects into JSON?
    //And this converting is done by an external library k/a JACKSON(SEE IN THE EXTERNAL LIBRARIES)
    //But using this library,we are getting the support of only JSON format and to get the support of the XML format,we have to add another dependency of JACKSON only(Jackson Dataformat XML » 3.1.3)
    //And now send the request from the Postman and now we will get the data in the XML format
    //But is there any way by which we can restrict the data that comes from the backend that it has to be in the JSON/XML format?
    //We can use the following :@GetMapping(path="jobPosts",produces={"application/json"})->by writing this,we are mentioning that this method/Controller returns only JSON data and now if we try to receive the data in the XML format,we will get the error:406 NOT ACCEPTABLE
    //@PostMapping(path="jobPost",consumes={"application/xml"}) and in the Postman use:key->Content-Type Value->application/JSON or application/XML(whichever format we want to send the data in)
    //By defaukt,Spring provides the JSON support

    //-------------------------------------SPRING DATA JPA---------------------------------------------------------
    //Now,we will connect our application with the database using SPRING DATA JPA
    //SPRING DATA JPA is the easiest module of Spring framework for connectiong with the databa se
    //But before that we are going to learn more about SPRING DATA JPA and how does it work?
    //And for that we are going back to our old project:SpringJDBCEx(in intellij open SpringJDBCEx)
    //And in that project notes are written in its SpringJdbcExApplication.java file

    //-----------------------------------IMPLEMENTING SPRING DATA JPA IN JOB PORTAL APP----------------------------
    //So far,we have been sending the data in the Repo Layer through the List but now we want to convert this into JPA,How do we do that?
    //First,we have to add the dependency of springDATA JPA and PostgreSql Driver
    //And then we are making changes in the JobRepo.java file(SEE JobRepo.java file)

    //Creating loadData() Controller:
    @GetMapping("load")
    public String loadData()
    {
        service.load();
        return "LOADED";
    }
    //Even after creating this Controller and the load() method in the service class,this project will not work
    //This is becuase we have to mention @Emtity,@Id and the properties in application.properties file which we did in the spring-data-jpa-ex project
    //Now,after doing all these things,test whether the Spring DATA JPA has been implemented successfully in our JOB PORTAL APP or not:
    //And to do that send a GET request to the url:load to load the data in the database through POSTMAN

    //Implementing SEARCH BY KEYWORD Functionality:
    //Now,we want that the client can search on the basis of a particular word
    //And for that,we are going to create a Controller:
    @GetMapping("jobPosts/keyword/{keyword}")
    public List<JobPost>searchByKeyword(@PathVariable("keyword") String keyword)
    {
        return service.searchByKeyword(keyword);
    }
}
