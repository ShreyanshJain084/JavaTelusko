package com.shreyansh.SpringJDBCEx.repositories;

import com.shreyansh.SpringJDBCEx.models.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepo {
    //When we are adding the h2 dependency,then by default,it adds the h2 database and jdbc driver
    //and if you want to save the data to the database,then it is done by JdbcTemplate and JdbcTemplate uses the DataSource to add the data and it will also instantiate the jdbc variable
    private JdbcTemplate jdbc;

    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    //The bean of JdbcTemplate will be created by the Spring
    @Autowired
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void save(Student s) {
        String sql = "insert into student (rollNo,name,marks) values (?,?,?)";
        int rows_affected = jdbc.update(sql, s.getRollNo(), s.getName(), s.getMarks());//jdbc.update is similar to executeUpdate();
        //executeUpdate()->used when we want to update the table(insert,rename,alter,delete)
        //executeQuery()->used when we want to use the select query
        //but here we will get the error:Table "STUDENT" not found (this database is empty); SQL statement:
        //this is beacuse we have RDBMS(h2),we have the dat
        // abase but we do not have the table since we have not told the h2 database to create the table for use
        //So,we will create the schema first and that is done by creating a new file:schema.sql and data.sql in resources folder
        System.out.println("Added... " + rows_affected + " :rows affected");
    }

    public List<Student> findAll() {
//       List<Student>ls=new ArrayList<>();
//       return ls;

        //After creating the data.sql and schema.sql files:
        String sql = "select * from student";
        //RowMapper is a Functional Interface that helps to fetch the data from the ResultSet
        //We can also convert the below function to a Functional interface as well
        RowMapper<Student> rm = new RowMapper<Student>() {
            @Override
            public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
                Student s = new Student();
                s.setRollNo(rs.getInt("rollNo"));
                s.setName(rs.getString("name"));
                s.setMarks(rs.getInt("marks"));
                return s;
            }
        };
        return jdbc.query(sql,rm);

        //Here we are manually pulling each column and build the object ourself.
        //Using BeanPropertyRowMapper (auto-mapping) we do not map the Object ourself:
        //List<Student> students = jdbc.query(
        //"select * from student",
        //new BeanPropertyRowMapper<>(Student.class)
        //);
        //That's it — no mapRow() override needed. Spring uses reflection to match each column name to a matching property name in Student (case-insensitive, and it also handles roll_no → rollNo style underscore-to-camelCase conversion).
        //Requirements for BeanPropertyRowMapper to work:
        //Student must have a no-arg constructor.
        //Student must have standard getters/setters for each field (e.g. getRollNo() / setRollNo()).
        //Column names in the SQL result should reasonably match the field names.

        //Notes:
        //Since h2 is an embedded datbase,spring knows where it is and what are the configurations required to connect with h2
        //When we are using an embedded database like h2 or derby,we get all the configurations and it works by default
        //but when we want to connect to the external DBMS,it may not work
        //So,how do we connect to an external RDBMS?
        //for that,you have to do the configurations manually,and for that you have to add dependencies of the RDBMS Driver in pom.xml and remove the h2 dependency from pom.xml file
        //And since,we are working with an external database,we need to configure the external RDBMS by ourselves,we can do that by using a separate file,XML configuration or you can use the configuration file to achieve that
        //or we can specify our configuration in application.properties file(see the application.properties file)
        //As soon as our application loads,it will look at this file and it will use the properties listed in this file.

    }
}
