package com.shreyansh.spring_boot_rest.service;

import com.shreyansh.spring_boot_rest.models.JobPost;
import com.shreyansh.spring_boot_rest.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//@Service
//public class JobService {
//    @Autowired
//    public JobRepo repo;
//
//
//    // method to add a jobPost
//    public void addJob(JobPost jobPost) {
//        repo.addJob(jobPost);
//
//    }
//
//
//    //method to return all JobPosts
//    public List<JobPost> getAllJobs() {
//        return repo.getAllJobs();
//
//
//    }
//    public JobPost getJob(int postId)
//    {
//        return repo.getJob(postId);
//    }
//    public void updateJob(JobPost job)
//    {
//        repo.updateJob(job);
//    }
//    public void deleteJob(int postId)
//    {
//        repo.deleteJob(postId);
//    }
//
//}

//------------------------------------IMPLEMENTING SPRING DATA JPA IN JOB PORTAL APPLICATION-------------------------
@Service
public class JobService {
    @Autowired
    public JobRepo repo;


    // method to add a jobPost
    public void addJob(JobPost jobPost) {
        repo.save(jobPost);

    }


    //method to return all JobPosts
    public List<JobPost> getAllJobs()
    {
        //int i=10/0;
        return repo.findAll();
    }
    public JobPost getJob(int postId)
    {
        return repo.findById(postId).orElse(new JobPost());
    }
    public void updateJob(JobPost job)
    {
        repo.save(job);
    }
    public void deleteJob(int postId)
    {
        repo.deleteById(postId);
    }

    //Now,we want that first to store some data in the database and for that we want to have a controller which will tell that going to this particular url,it will load the data in the database
    //So,for that,we will create a Controller:loadData()

    public void load()
    {
        List<JobPost> jobs = new ArrayList<>(Arrays.asList(

        new JobPost(1, "Java Developer", "Must have good experience in core Java and advanced Java", 2,
                List.of("Core Java", "J2EE", "Spring Boot", "Hibernate")),


        new JobPost(2, "Frontend Developer", "Experience in building responsive web applications using React", 3,
                List.of("HTML", "CSS", "JavaScript", "React")),


        new JobPost(3, "Data Scientist", "Strong background in machine learning and data analysis", 4,
                List.of("Python", "Machine Learning", "Data Analysis")),


        new JobPost(4, "Network Engineer", "Design and implement computer networks for efficient data communication", 5,
                List.of("Networking", "Cisco", "Routing", "Switching")),


        new JobPost(5, "Mobile App Developer", "Experience in mobile app development for iOS and Android", 3,
                List.of("iOS Development", "Android Development", "Mobile App"))
));
        repo.saveAll(jobs);
    }
    public List<JobPost>searchByKeyword(String keyword)
    {
        return repo.findByPostProfileContainingOrPostDescContaining(keyword,keyword);
    }
}


