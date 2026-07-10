package com.shreyansh.spring_boot_rest.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Component
//public class JobPost
//{
//
//    private int postId;
//    private String postProfile;
//    private String postDesc;
//    private Integer reqExperience;
//    private List<String> postTechStack;
//}

//----------------------------------IMPLEMENTING SPRING DATA JPA IN OUR JOB PORTAL APP--------------------------------
@Data
@NoArgsConstructor
@AllArgsConstructor
@Component
@Entity
public class JobPost
{
    @Id
    private int postId;
    private String postProfile;
    private String postDesc;
    private Integer reqExperience;
    private List<String> postTechStack;
}
