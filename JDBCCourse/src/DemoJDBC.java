import java.sql.*;
public class DemoJDBC
{
    /*
       JDBC STEPS:
       1)Import the packages(java.sql.*)
       2)Register and Load the Driver(the JAR file that we have downloaded is used to get the Driver and for different DBMS,we have different JAR files)
       3)Create the Connection
       4)Create the Statement
       5)Execute the Statement
       6)Process the results
       7)Close the connection(close the connection is important to prevent the memory and the resources leakage)
     */
    public static void main(String[] args) throws ClassNotFoundException, SQLException
    {
        //Registering and Loading the Driver:
        Class.forName("org.postgresql.Driver");


        //Creating the Connection:
        String url="jdbc:postgresql://localhost:5432/Student";
        String user="postgres";
        String password="Hawk@2001";
        Connection con=DriverManager.getConnection(url,user,password);//Connection is an interface and DriverManager is a utility class getConnection() returns an Object of Connection interface
        System.out.println("Connection Established");

        //Creating and Executing the Statements:
        //But wait why are we even connecting to the database,to get the data right
        //But we can do it by writing the SQl query in the RDMBS itself and that is the one way
        //But we can also do it by writing the java code as below:

        //String query="select name from student where sid=1";
        //Statement st=con.createStatement();//Statement is an interface
        //ResultSet rs=st.executeQuery(query);//ResultSet is also an interface and when we are only using a query which only fetches data from the database,then we use executequery() but when we are writing a query to update or to insert in the database then we use execute()
        //By default,the pointer in ResultSet is before the first row and to move it one row ahead,we use rs.next() as used below:

        //System.out.println(rs.next());//also rs.next() is used to check that whether we have got the data through the query or not
        //String name=rs.getString("name");//we can also use column index here
        //System.out.println(name);//Shreyansh

        //Getting Multiple rows in a single query:
        //String query="select * from student";
        //Statement st=con.createStatement();
        //ResultSet rs=st.executeQuery(query);
        //while(rs.next())
        //{
        //System.out.println(rs.getInt(1)+"-"+rs.getString(2)+"-"+ rs.getInt(3));
        //}

        //CRUD Operations:
        //String query="insert into student values (5,'gautam',45)";
        //Statement st=con.createStatement();
        //st.execute(query);//execute is used if we want to insert,update,delete something in the database
        //The method execute() returns a boolean value:
        //true → the SQL statement returned a ResultSet (typically a SELECT query).
        //false → the SQL statement returned an update count or no result (typically INSERT, UPDATE, DELETE, CREATE TABLE, etc.).

        //String query="update student set name='himanshu' where sid=5";
        //Statement st=con.createStatement();
        //st.execute(query);//execute is used if we want to insert,update,delet something in the database

        //String query="delete from student where sid=5";
        //Statement st=con.createStatement();
        //st.execute(query);//execute is used if we want to insert,update,delet something in the database

        //Prepared Statement:
        //What if the query used the variables which are coming from the user as an input from the console or from the frontend:
        //Prepared Statement can be used to avoid the comma,double qutes types of query syntax,to avoid SQL injections,to improve the performance and that is done by caching the queries
        //Everytime we fire a query that query is sent to the database via the JDBC but we can cache the query using Prepared Statement and that is how we can improve the performance
        //Whenever we want to execute a stored procedure,we use the callable statement
        //If we want to change the structure of the table like drop,update,alter->use Statement,also for the select query
        //otherwise prefer to use Prepared Statement
        int sid=102;
        String name="Shubh";
        int marks=20;
        String query="insert into student values(?,?,?)";
        PreparedStatement ps=con.prepareStatement(query);//PreparedStatement is an interface which extends the Statement interface and this gives you the precomilerd query whcih you can use for the caching purpose
        ps.setInt(1,sid);
        ps.setString(2,name);
        ps.setInt(3,marks);
        ps.execute();
        con.close();
        System.out.println("Connection Closed");
    }
}
