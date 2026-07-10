package com.shreyansh.SpringJDBCEx;

import com.shreyansh.SpringJDBCEx.models.Student;
import com.shreyansh.SpringJDBCEx.services.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Scope;

@SpringBootApplication
public class SpringJdbcExApplication {

	public static void main(String[] args)
	{
		//Notes:
		//in this project, we have added two dependencies:1)jdbc 2)h2 database while creating the project from start.spring.io
		//In this project,we are using h2 database which is an in-memory database(in-memory means when you close the application,you will loose the data)
		//h2 is a light weight database and it provides with the JDBC Driver
		//h2 database provides the connection pooling with the help of Hikari
		//h2 gives you data source and it also gives you with a default database and it will not give you the tables
		//h2 provides a default database available for us
		ApplicationContext context=SpringApplication.run(SpringJdbcExApplication.class, args);
		Student s1=context.getBean(Student.class);
		StudentService service=context.getBean(StudentService.class);
		s1.setRollNo(4);
		s1.setName("Shreyansh");
		s1.setMarks(37);
		service.addStudent(s1);//Added...
		System.out.println(service.getStudents());//[]

		//-------------------Spring Data JPA-----------------------------------------------
		//Before going to the Spring Data JPA,we are first learning more about ORM
		//ORM->
		//Everything in java roams around the Objects but how do we store that Object in the database?
		//Like if we want to store the Object in the database,then we need to tell the database:Database name,table name,columns name,columns type,data,etc.
		//So,we need to tell the database ourselves all these things
		//So,we have a tool which maps the Java class Objects to the Relational data that is stored in the database and that tools are k/a ORMs tools
		//Like these tools map the Java classes to the relational data:class name->table name,class properties->column names,class properties types->columns data types,Objects->rows,etc.
		//Like there are many ORM tools:Spring ORM,Hibernate,etc.
		//But suppose if we are working with a particular ORM tool and later if we want to switch our tool,then we need to modify a lot of code and therefore we need to have a specification and every ORM tool follows that specification
		//And this specification is k/a Spring Data JPA(It is just a specification)
		//Now,we are creating a new project using start.spring.io
		//Now,open the project:spring-data-jpa-ex in INTELLIJ
		//In the spring-data-jpa-ex project,we have copied Student.java,application.properties files from SpringJDBCEx project and we have not created the service layer in the spring-data-jpa-ex project
		//AAGE K NOTES WHI MILENGE(in SpringDataJpaExApplication.java file)
	}

}
