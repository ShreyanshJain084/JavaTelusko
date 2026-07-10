package com.shreyansh.spring_data_jpa_ex;

import com.shreyansh.spring_data_jpa_ex.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {//This Integer is the data type of the primary key of our table

//    @Query("select s from Student s where s.name=?1")//@Query Annotation is used to tell the Spring execute this query whenever someone executes/calls this method
    //This query in brackets is written in JPQL(JPA Query Language) in which we have to write the class name instead of the table name and write the properties name instead of the column names
//    List<Student>findByName(String name);//findByName will return a List of Student Objects because there can be several Studenta having the same name

    //The following method works even if we do not write the Annotaion and the query and this is because:
    //Spring uses something called DSL(Domain Specific Language) which creates certain additional methods by looking at the class which are not defined in the JPA Repository (These methods work for most of the things but not for everything like if we use the method:findBySName then it will not work because in the class,we have not any field by SName)
    //Like findByName,findByMarks,findByMarksGreaterThan,etc.
//    List<Student>findByName(String name);
//    List<Student>findByMarks(int marks);
//    List<Student>findByMarksLessThan(int marks);


    //NOTES(Regarding the @Query Annotation and the query written):
    //@Query("select s from Student s where s.name=?1")
    //    Explain what is this Annotation here @Query?
    //    And why we have used Student s and not Student st is not working?
    //    And also will List<Student>findByNAME() will work?
    //
    //            5:12 PM
    //    @Query Annotation in Spring Data JPA
    //    What is @Query?
    //    @Query is a Spring Data JPA annotation that lets you define custom JPQL (Java Persistence Query Language) or native SQL queries directly on repository methods, instead of relying on Spring's auto-generated queries.
    //
    //    java
    //    @Query("select s from Student s where s.name = ?1")
    //    List<Student> findStudentsByName(String name);
    //    Breaking Down the Query
    //    select s from Student s where s.name = ?1
    //            ↑              ↑               ↑
    //    alias (s)     Entity class    ?1 = 1st method parameter
    //    This is JPQL, not SQL — so Student refers to your Java entity class, not the database table name.
    //
    //    Why s and not st?
    //    Both work fine. s is just an alias (like SQL's AS). You can use any valid identifier:
    //
    //            java
    //// All of these are valid ✅
    //            "select s from Student s where s.name = ?1"
    //            "select st from Student st where st.name = ?1"
    //            "select student from Student student where student.name = ?1"
    //            The only rule is that the alias you define must be used consistently within the same query:
    //
    //            java
    //// ❌ This will FAIL — alias mismatch
    //            "select s from Student st where st.name = ?1"
    ////      ↑ declared as 'st' but used 's' here
    //            So if st wasn't working for you, the issue was likely an alias mismatch inside the query, not the alias name itself.
    //
    //            Will List<Student> findByNAME() Work?
    //    No, for two reasons:
    //
    //    Issue	Explanation
    //    Case sensitivity	Spring derives queries from method names using camelCase. NAME won't be recognized — use Name
    //    Missing parameter	You need to pass a value to search by
    //            java
    //    // ❌ Won't work
    //    List<Student> findByNAME();
    //
    //    // ✅ Correct derived query method
    //    List<Student> findByName(String name);
    //    Spring will auto-generate SELECT * FROM student WHERE name = ? for you — no @Query needed for simple cases like this.
    //
    //    When to Use @Query vs Derived Methods
    //    java
    //    // Simple → use derived method (no @Query needed)
    //    List<Student> findByName(String name);
    //
    //    // Complex → use @Query
    //    @Query("select s from Student s where s.name = ?1 and s.age > ?2")
    //    List<Student> findByNameAndAgeGreaterThan(String name, int age);







}
