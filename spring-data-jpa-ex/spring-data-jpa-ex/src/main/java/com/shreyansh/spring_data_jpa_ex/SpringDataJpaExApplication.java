package com.shreyansh.spring_data_jpa_ex;

import com.shreyansh.spring_data_jpa_ex.models.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Optional;

@SpringBootApplication
public class SpringDataJpaExApplication
{

	public static void main(String[] args)
	{

		ApplicationContext context=SpringApplication.run(SpringDataJpaExApplication.class, args);

		Student s1=context.getBean(Student.class);
		Student s2=context.getBean(Student.class);
		Student s3=context.getBean(Student.class);

		s1.setRollNo(1);
		s1.setName("Shreyansh");
		s1.setMarks(12);

		s2.setRollNo(2);
		s2.setName("Shreyanshu");
		s2.setMarks(13);

		s3.setRollNo(3);
		s3.setName("Kapil");
		s3.setMarks(33);

		StudentRepo repo=context.getBean(StudentRepo.class);


		//SAVING THE DATA IN THE DB USING SpringDataJPA:
		//Now,we will save the Student s1 in the database:
//		repo.save(s1);
		//And while doing this we are getting:ERROR: relation "student" does not exist
		//This is because we have nowhere told the Spring to make the table for us:
		//Spring is using hibernate behind the scene and so we have to tell the hibernate to create the table for us:
		//And to do that we have to add a property:spring.jpa.hibernate.ddl-auto=create (but it will create the table everytime we load the application,everytime we load the application,it will drop the previous table and will create a new table but we do not want that and so we will use update instead of create which simply means that if do not have the table,crate one table and if already have a table,update that table) in the application.properties file
//	    repo.save(s2);
//		repo.save(s3);

		//FETCHING THE DATA FROM THE DB USING SpringDataJPA:
//		System.out.println(repo.findAll());

		//FETCHING THE DATA FROM THE DB USING SpringDataJPA:

//		Optional<Student> s=repo.findById(67);
//		System.out.println(s);//Optional.empty

//		Student s9=repo.findById(90).get();
//		System.out.println(s9);//Exception in thread "main" java.util.NoSuchElementException: No value present

//		System.out.println(repo.findById(3));//Optional[Student{rollNo=3, name='Kapil', marks=33}]
//		System.out.println(s.orElse(new Student()));//Student{rollNo=0, name='null', marks=0}

		//FETCHING THE DATA FROM THE DB ON THE BASIS OF A COLUMN USING SpringDataJPA :
//		System.out.println(repo.findByName("Shreyanshu"));//[Student{rollNo=2, name='Shreyanshu', marks=13}]
//		System.out.println(repo.findByMarks(33));//[Student{rollNo=3, name='Kapil', marks=33}]
//		System.out.println(repo.findByMarksLessThan(29));

		//UPDATE AND DELETE:
		s2.setRollNo(2);
		s2.setName("Chuttu");
		s2.setMarks(44);
		repo.save(s2);//If we already have the data in the database,it will first fire a select query and then it will fire the update query and if we do not have the data in the database then it will fire the create query
	    repo.delete(s2);

		//Now,we will implement this Spring DATA JPA in JobPortal project
		//Open spring-boot-rest project in Intellij
		//AAGE K NOTES WHI MILENGE(IMPLEMENTING SPRING DATA JPA IN JOB PORTAL APP->continue from this heading in JobRestController.java file)
	}

}
