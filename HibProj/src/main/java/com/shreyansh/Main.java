package com.shreyansh;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Arrays;
import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        //-----------------------------SAVING DATA IN THE DATABASE TABLE-----------------------------------
        //We have different ORMs in the market and all of them use their own names and their own conventions,so we have made standardized conventions and naming called JPA
        //Q.What is JPA?
        //JPA(Java Persistence API)is a Java specification that defines a standard way to map Java objects to database tables and perform database operations.
        //Think of it this way:
        //JPA=Rules/Specification
        //Hibernate=Implementation of those rules
        //Hibernate is one of the most popular JPA providers.
//        Student s1=new Student();
//        s1.setsName("Kapil");
//        s1.setRollNo(3);
//        s1.setsAge(24);

//        Configuration cfg=new Configuration();
        //Configuration is a class.It is used to do the Configuration.In Configuration,we have to mention the database name,useername,password,etc.
        //Now,we have to do the configuration and the configuration can be done in two types:using xml file or using the Annotations
        //first we are seeing using the xml file:
        //So,we know that all the xml files are loacted in the resources ,so we need a file in resources
//        cfg.addAnnotatedClass(com.shreyansh.Student.class);//It tells Hibernate:"The Student class is an entity class that contains mapping information through annotations. Include it in the Hibernate configuration."
        //addAnnotatedClass(...):
        //Hibernate scans the annotations in the class and registers the mapping.
        //cfg.addAnnotatedClass(Student.class);
        //means:
        //Register Student as an entity.
        //Read its annotations.
        //Learn which table it maps to.
        //Learn which fields map to which columns.
        //Learn which field is the primary key.
//        cfg.configure();
        //cfg.configure()->is a Hibernate method that tells Hibernate to load configuration settings from the default hibernate.cfg.xml file.
        //What gets loaded?
        //Hibernate reads settings such as:
        //<property name="hibernate.connection.driver_class">
        //  com.mysql.cj.jdbc.Driver
        //</property>
        //<property name="hibernate.connection.url">
        //    jdbc:mysql://localhost:3306/studentdb
        //</property>
        //<property name="hibernate.connection.username">
        //    postgresql
        //</property>
        //<property name="hibernate.connection.password">
        //    Hawk@2001
        //</property>
        //and entity mappings like:
        //<mapping class="com.shreyansh.Student"/>

        //If your file has a different name:
        //cfg.configure("my-hibernate.xml");
        //Hibernate will load that file instead of hibernate.cfg.xml.

//        SessionFactory sf=cfg.buildSessionFactory();
        //SessionFactory is an interface.buildsessionFactory gives you the object of SessionFactory.
//        Session session=sf.openSession();
        //Session is an interface.SessionFactory is used to create multiple sessions
        //Connecting the application with the database is a costly affair and for that we need to open session and we can open the session any number of times
        //for any unit of work,we will be using a new session
        //SessionFactory is a heavy-weight Object,so create its object only once per database in your application
        //Now,we are saving a data in the database and this is a transaction and therefore we have to commit the transaction
//        Transaction t=session.beginTransaction();
//        session.persist(s1);
//        t.commit();
        //SessionFactory is a heavy Object and is using the resources so it is better to close the session and the seesionFactory
//        session.close();
//        sf.close();
        //Hibernate,behind the scene,is using the JDBC

        //-------------------------------------FETCHING THE DATA FROM THE DATABASE TABLE-----------------------
        //Transaction is not required for fetching the data from the database table as it is not making any change in the database
//        Configuration cfg=new Configuration();
//        cfg.addAnnotatedClass(com.shreyansh.Student.class);
//        cfg.configure();
//        SessionFactory sf=cfg.buildSessionFactory();
//        Session session=sf.openSession();
//
//        Student s2=null;
//        s2=session.find(Student.class,2);//Hibernate will automatically convert the data returned into a Student Object
//        System.out.println(s2);
//
//        session.close();
//        sf.close();

        //------------------------------------UPDATING THE DATA IN THE TABLE--------------------------------------
//        Configuration cfg=new Configuration();
//        cfg.addAnnotatedClass(com.shreyansh.Student.class);
//        cfg.configure();
//        SessionFactory sf=cfg.buildSessionFactory();
//        Session session=sf.openSession();

//        Student st=new Student();
//        st.setRollNo(3);
//        st.setsName("Chuttu");
//        st.setsAge(24);

//        Transaction t= session.beginTransaction();
//        session.merge(st);//merge behaves like save or update(if it does not exist in the database,it will create a new entry in the database otherwise it will update it)
        //session.merge();->it fires two queries one after the other:first it fires a select query to find if the data is already present in the database or not,if not it will then fire the insert query and if it is already present in the database then it will fire the update query and since it is updating/inserting in the database,we need Transaction for that.
//        t.commit();
//        session.close();
//        sf.close();

        //------------------------------DELETING DATA FROM THE DATABASE-------------------------------------
//        Configuration cfg=new Configuration();
//        cfg.addAnnotatedClass(com.shreyansh.Student.class);
//        cfg.configure();
//        SessionFactory sf=cfg.buildSessionFactory();
//        Session session=sf.openSession();
//        //First fetch the data which we want to delete:
//        Student st=session.find(Student.class,3);
//        //And then delete the data and since we are making changes in the database,we need to use the Transaction:
//        Transaction t=session.beginTransaction();
//        session.remove(st);
//        t.commit();
//        session.close();
//        sf.close();

        //-----------------------------LEARNING ANNOTATIONS TO CUSTOMIZE THE TABLE------------------------
        //Creating the Object for Alien class and save it in the database:
//        Configuration cfg=new Configuration();
//        cfg.addAnnotatedClass(com.shreyansh.Alien.class);
//        cfg.configure();
//        SessionFactory sf=cfg.buildSessionFactory();
//        Session session=sf.openSession();
//
//        Alien a=new Alien();
//        a.setAid(1);
//        a.setAname("Shreyansh");
//        a.setTech("JAVA");
//
//        Transaction t= session.beginTransaction();
//        session.persist(a);
//        t.commit();
//        session.close();
//        sf.close();

        //-------------------------------EMBEDDABLE ANNOTATION---------------------------------------------
        //So far,we have been using the datatype as int,float,String,etc. in the java code and that is stored in the database in the type of integer,text,etc.
        //This is done by JDBC.type but what if we want to store the complex type such as Laptop(Object)
        //So,we can create the Laptop table in the database but I do not want to create the Laptop table and instead I want that the Laptop Object is Embedded in the Alien table
        //So,we need to use the Embeddable annotation
        //We have created another class named Laptop and we have not used the Annotations such as @Entity and @Id because we are not storing it in the database
//        Configuration cfg=new Configuration();
//        cfg.addAnnotatedClass(com.shreyansh.Alien.class);
//        cfg.configure();
//        SessionFactory sf=cfg.buildSessionFactory();
//        Session session=sf.openSession();
//
//        Laptop l=new Laptop();
//        l.setBrand("Pavillion");
//        l.setModel("AMD Ryzen5");
//        l.setRam(16);
//
//        Alien a=new Alien();
//        a.setTech("Java");
//        a.setAname("Shreyansh");
//        a.setAid(1);
//        a.setLaptop(l);
//
//        Transaction t= session.beginTransaction();
//        session.persist(a);
//        t.commit();
//        session.close();//If we have not used the Annotation:@Embeddable then it will give wrror: Could not determine recommended JdbcType for Java type 'com.shreyansh.Laptop'
//        sf.close();

        //-----------------------------------------RELATIONSHIPS-------------------------------------------
        //Since Laptop is an Object or a class,it should have a separate Entity right
        //But suppose one alien has many laptops,then it will not be possible to put them in the Alien table because then there will be duplicate primary keys which is not possible:
        //alien_id  laptop_id
        //102        1
        //102        2
        //So,we need to create a separate table for the Laptop class as well
        //But how do we maintain the relationships?
        //One-to-One relationship:
        //Suppose we have a constraint that one alien has only one laptop,in that case we can have a separate column(laptop_id) as a foreign key in the alien table
        //One-to-Many relationship:
        //Suppose we have a constraint that one alien can have multiple laptops,in that case we cannot have a separate coiumn in the Alien table because then the primary key would be duplicated,instead we can have a separate column(alien_id) as a foreign key in the Laptop table
        //or the other way can be we can have a separate table named alie_laptop having columns as (alien_id,laptop_id) where the combination of both of these columns is treated as a composite primary key
        //Many-to-Many relationship:
        //In this case,it is mandatory to have a separate table named alie_laptop having columns as (alien_id,laptop_id) where the combination of both of these columns is treated as a composite primary key

        //One-to-One:
//        Configuration cfg=new Configuration();
//        cfg.addAnnotatedClass(com.shreyansh.Alien.class);
//        cfg.addAnnotatedClass(com.shreyansh.Laptop.class);
//        cfg.configure();
//        SessionFactory sf=cfg.buildSessionFactory();
//        Session session=sf.openSession();
//        Transaction t=session.beginTransaction();
//
//        Laptop l=new Laptop();
//        l.setLid(1);
//        l.setBrand("Pavillion");
//        l.setModel("AMD RYZEN 5");
//        l.setRam(16);
//
//        Alien a=new Alien();
//        a.setAid(101);
//        a.setAname("Shreyansh");
//        a.setTech("JAVA");
//        a.setLaptop(l);
//        session.persist(l);
//        session.persist(a);
//        t.commit();
//        session.close();
//        sf.close();

        //One-to-Many(Using separate Table)(Alien Table mein Laptop ka kuch nhi h aur Laptop Table mein alien ka kuch nhi h aur ek third Table bnta h):
//        Laptop l1=new Laptop();
//        l1.setLid(1);
//        l1.setBrand("Pavillion");
//        l1.setModel("AMD RYZEN 5");
//        l1.setRam(16);
//
//        Laptop l2=new Laptop();
//        l2.setLid(2);
//        l2.setBrand("Asus");
//        l2.setModel("XPS");
//        l2.setRam(32);
//
//        Alien a=new Alien();
//        a.setAid(101);
//        a.setAname("Shreyansh");
//        a.setTech("JAVA");
//        a.setLaptops(Arrays.asList(l1,l2));
//
//        Configuration cfg=new Configuration();
//        cfg.addAnnotatedClass(com.shreyansh.Alien.class);
//        cfg.addAnnotatedClass(com.shreyansh.Laptop.class);
//        cfg.configure();
//        SessionFactory sf=cfg.buildSessionFactory();
//        Session session=sf.openSession();
//        Transaction t=session.beginTransaction();
//        session.persist(l1);
//        session.persist(l2);
//        session.persist(a);
//        t.commit();
//        session.close();
//        sf.close();

        //One-to-Many(Using an Alien reference in the Laptop table because only one laptop belongs to only one alien):
//        Laptop l1=new Laptop();
//        l1.setLid(1);
//        l1.setBrand("Pavillion");
//        l1.setModel("AMD RYZEN 5");
//        l1.setRam(16);
//
//        Laptop l2=new Laptop();
//        l2.setLid(2);
//        l2.setBrand("Asus");
//        l2.setModel("XPS");
//        l2.setRam(32);
//
//        Alien a=new Alien();
//        a.setAid(101);
//        a.setAname("Shreyansh");
//        a.setTech("JAVA");
//        a.setLaptops(Arrays.asList(l1,l2));
//
//        l1.setAlien(a);
//        l2.setAlien(a);
//
//
//        Configuration cfg=new Configuration();
//        cfg.addAnnotatedClass(com.shreyansh.Alien.class);
//        cfg.addAnnotatedClass(com.shreyansh.Laptop.class);
//        cfg.configure();
//        SessionFactory sf=cfg.buildSessionFactory();
//        Session session=sf.openSession();
//        Transaction t=session.beginTransaction();
//        session.persist(l1);
//        session.persist(l2);
//        session.persist(a);
//        //Even this will create a separate table alien_laptop so how we could stop from being getting this table?
//        //This is a ego issue problem Alien is also maintaing a third table and the Laptop table itself is having a foreign key of the Alien table
//        //So,we have to tell the Alien table that it is already mapped
//        //and this is done by (mappedBy="alien") in the Alien table
//        //and this will stop from getting the third table (alien_laptop)
//        t.commit();
//        session.close();
//        sf.close();

        //Many-to-Many:
//        Laptop l1=new Laptop();
//        l1.setLid(1);
//        l1.setBrand("Pavillion");
//        l1.setModel("AMD RYZEN 5");
//        l1.setRam(16);
//
//        Laptop l2=new Laptop();
//        l2.setLid(2);
//        l2.setBrand("Asus");
//        l2.setModel("XPS");
//        l2.setRam(32);
//
//        Laptop l3=new Laptop();
//        l3.setLid(3);
//        l3.setBrand("Apple");
//        l3.setModel("Macbook");
//        l3.setRam(8);
//
//        Alien a1=new Alien();
//        a1.setAid(101);
//        a1.setAname("Shreyansh");
//        a1.setTech("JAVA");
//
//
//        Alien a2=new Alien();
//        a2.setAid(102);
//        a2.setAname("Shreyanshu");
//        a2.setTech("PYTHON");
//
//
//        Alien a3=new Alien();
//        a3.setAid(103);
//        a3.setAname("Chuttu");
//        a3.setTech("SQL");
//
//        a1.setLaptops(Arrays.asList(l1,l2));
//        a2.setLaptops(Arrays.asList(l2,l3));
//        a3.setLaptops(Arrays.asList(l1));
//
//        l1.setAliens(Arrays.asList(a1,a3));
//        l2.setAliens(Arrays.asList(a1,a2));
//        l3.setAliens(Arrays.asList(a2));
//
//        Configuration cfg=new Configuration();
//        cfg.addAnnotatedClass(com.shreyansh.Alien.class);
//        cfg.addAnnotatedClass(com.shreyansh.Laptop.class);
//        cfg.configure();
//        SessionFactory sf=cfg.buildSessionFactory();
//        Session session=sf.openSession();
//        Transaction t=session.beginTransaction();
//        session.persist(l1);
//        session.persist(l2);
//        session.persist(l3);
//
//        session.persist(a1);
//        session.persist(a2);
//        session.persist(a3);
//        //This will create two extra tables:
//        //alien_laptop and laptop_alien
//        //so both the classes Laptop and the Alien classes are thinking that it is their responsibilities to map the relationship
//        //and so we have to tell them one of you map it
//        //Here,we are telling the Laptop class that it is mapped by the laptops variable of the Alien class
//        //@ManyToMany(mappedBy = "laptops") in the Laptop class
//        t.commit();
//
//        Alien a5=session.find(Alien.class,103);
//        System.out.println(a5);
//        session.close();
//        sf.close();

        //--------------------------------EAGER FETCHING AND LAZY FETCHING---------------------------------
//        Laptop l1=new Laptop();
//        l1.setLid(1);
//        l1.setBrand("Pavillion");
//        l1.setModel("AMD RYZEN 5");
//        l1.setRam(16);

//        Laptop l2=new Laptop();
//        l2.setLid(2);
//        l2.setBrand("Asus");
//        l2.setModel("XPS");
//        l2.setRam(32);

//        Laptop l3=new Laptop();
//        l3.setLid(3);
//        l3.setBrand("Apple");
//        l3.setModel("Macbook");
//        l3.setRam(8);

//        Alien a1=new Alien();
//        a1.setAid(101);
//        a1.setAname("Shreyansh");
//        a1.setTech("JAVA");
//
//
//        Alien a2=new Alien();
//        a2.setAid(102);
//        a2.setAname("Shreyanshu");
//        a2.setTech("PYTHON");



        //Here we are only dealing with One-to-Many relationship:
//        a1.setLaptops(Arrays.asList(l1,l2));
//        a2.setLaptops(Arrays.asList(l3));




//        Configuration cfg=new Configuration();
//        cfg.addAnnotatedClass(com.shreyansh.Alien.class);
//        cfg.addAnnotatedClass(com.shreyansh.Laptop.class);
//        cfg.configure();
//        SessionFactory sf=cfg.buildSessionFactory();
//        Session session=sf.openSession();
//        Transaction t=session.beginTransaction();
//        session.persist(l1);
//        session.persist(l2);
//        session.persist(l3);
//
//        session.persist(a1);
//        session.persist(a2);

        //This will create two extra tables:
        //alien_laptop and laptop_alien
        //so both the classes Laptop and the Alien classes are thinking that it is their responsibilities to map the relationship
        //and so we have to tell them one of you map it
        //Here,we are telling the Laptop class that it is mapped by the laptops variable of the Alien class
        //@ManyToMany(mappedBy = "laptops") in the Laptop class
//        t.commit();

//        Alien a5=session.find(Alien.class,101);
        //When we are running this code,then we can see that it is not firing this query
        //So,here comes the concept of caching which is provided by the Hibernate but it is not provided by the JDBC by default.Caches are of two levels:level1 and level2
        //So,basically here,we are firing the select and the insert query in the same session
        //and when it is in the same session,it will not fire the query to the database and basically it will check from the same session.Level1 cache works in the same session.Hibernate provides you with the level1 cache by default
        //So we will create another session and try to execute the select query there
//        System.out.println(a5);
//        Session session1=sf.openSession();
//        Alien a5=session1.find(Alien.class,101);//Now,it will fire the select query
        //Here we can see that it is firing the query to get the details of the Alien like aid,aname,tech but it is not firing the query to get the details of the laptop(lid,brand,model,etc.)
        //This is becuase when you have a collection in your entity,it basically uses something called a LAZY FETCHING
        //but when you need it i.e. user needs the data like below code(System.out.println(a5);)then it will give all the details(aid,anme,tech,lid,brand,model,ram,etc.).This is k/a EAGER FETCHING
        //We can set the fetch type:(in Alien class)
        //@OneToMany(fetch=Fetch.Type.EAGER)
        //private List<Laptop>laptops;
        //After doing this,if we do not write System.out.println(a5);,even then all the detatils including that of the Laptop class will be fetched
//        System.out.println(a5);
//        session1.close();
//        session.close();
//        sf.close();

        //----------------------------HIBERNATE QUERY LANGUAGE-------------------------------------------------
        //HQL is derived from SQL.If we want to fetch the data from the field other than primary key,then how could we do that?
        //We can write SQL which is called a native query
        //But if we don't want to use SQL,then we could use HQL
        //Instead of using the name of the table,we use the name of the entity in case of HQL,instead of using the name of the column,we use the name of the property

        //use update instead of create in the hibernate.cfg.xml
//        Laptop l1=new Laptop();
//        l1.setLid(4);
//        l1.setBrand("Pavillion");
//        l1.setModel("Strix");
//        l1.setRam(32);
//
//        Configuration cfg=new Configuration();
//        cfg.addAnnotatedClass(com.shreyansh.Laptop.class);
//        cfg.configure();
//        SessionFactory sf=cfg.buildSessionFactory();
//        Session session=sf.openSession();
//        Transaction t=session.beginTransaction();
//        session.persist(l1);
//        Laptop l=session.find(Laptop.class,3);
//        System.out.println(l);
        //Now,suppose I want to fetch based on Ram,how could we do that?
        //and for that purpose,we use HQL
        //select * from laptop where ram=32;->SQL
        //from Laptop where ram=32;->HQL
        //Now,to execute this we have to get a query:
//        Query query= session.createQuery("from Laptop");//Query is an interface
//        List<Laptop> laptops=query.getResultList();//->returns a List of values unlike JDBC where we get the ResultSet and we have to take out the each value manually from the ResultSet and put it in the List of Objects but hibernate returns a List of Objects
//        System.out.println(laptops);

//        Query query= session.createQuery("from Laptop where ram=32",Laptop.class);
//        List<Laptop> laptops=query.getResultList();
//        System.out.println(laptops);

//        Query query= session.createQuery("from Laptop where brand='Pavillion'");//Query is an interface
//        List<Laptop> laptops=query.getResultList();//->returns a List of values unlike JDBC where we get the ResultSet and we have to take out the each value manually from the ResultSet and put it in the List of Objects but hibernate returns a List of Objects
//        System.out.println(laptops);

//        String b="Pavillion";
//        Query query= session.createQuery("from Laptop where brand=?1");//Query is an interface
//        query.setParameter(1,b);
//        List<Laptop> laptops=query.getResultList();//->returns a List of values unlike JDBC where we get the ResultSet and we have to take out the each value manually from the ResultSet and put it in the List of Objects but hibernate returns a List of Objects
//        System.out.println(laptops);

//        String b="Pavillion";
//        Query query= session.createQuery("select Model from Laptop where brand=?1");//Query is an interface
//        query.setParameter(1,b);
//        List<String> laptops=query.getResultList();//->returns a List of values unlike JDBC where we get the ResultSet and we have to take out the each value manually from the ResultSet and put it in the List of Objects but hibernate returns a List of Objects
//        System.out.println(laptops);


//          String b="Pavillion";
//        Query query= session.createQuery("select brand,Model from Laptop where brand=?1");//Query is an interface
//        query.setParameter(1,b);
//        List<Object[]> laptops=query.getResultList();//->returns a List of values unlike JDBC where we get the ResultSet and we have to take out the each value manually from the ResultSet and put it in the List of Objects but hibernate returns a List of Objects
//        for(Object[] data:laptops)
//        {
//            System.out.println((String)data[0]+" "+(String)data[1]);
//        }
//        System.out.println(laptops);

//        t.commit();
//        session.close();
//        sf.close();

        //-------------------------------GET VS LOAD---------------------------------------------------------
        //Instead of fetching the data from the find method,if we try to fetch the data using the load() method,then it will not fire the select query unless we want to print the resultset(Lazy Loading)
        //but in case of find() method,the select query is always fired(Eager Loading)
        //In the newer version of Hibernate,this Load() method is deprecated
        //Instead we have to use the byId() method as below:
        //Laptop laptop=session.byId(Laptop.class).session.getReference(Laptop.class,2);//This is same as Load() method,no difference at all
        //If we print the resultSet only then it will fire the select query,otherwise it will not fire the select query

        //------------------------------LEVEL 2 CACHE----------------------------------------------------------
        //By default,Hibernate gives you the Level 1 cache but to use the Level 2 cache,we have to use the external librar(caffeine,ehcache)
//        Configuration cfg=new Configuration();
//        cfg.addAnnotatedClass(com.shreyansh.Laptop.class);
//        cfg.configure();
//        SessionFactory sf=cfg.buildSessionFactory();
//        Session session=sf.openSession();
//        Transaction t= session.beginTransaction();
//        Laptop l1=session.find(Laptop.class,1);
//        Laptop l2=session.find(Laptop.class,1);
        //fires the select query only once(LEVEL1 CACHE)
        //But if we do it in different sessions:
//        Configuration cfg=new Configuration();
//        cfg.addAnnotatedClass(com.shreyansh.Laptop.class);
//        cfg.configure();
//        SessionFactory sf=cfg.buildSessionFactory();
//        Session session=sf.openSession();
//        Transaction t= session.beginTransaction();
//        Laptop l1=session.find(Laptop.class,1);
//        Session session1= sf.openSession();
//        Laptop l2=session1.find(Laptop.class,1);
        //Now,it is firing the query two times because we are fetching the data in different sessions
        //and that means the level 2 cache is not implemented by default
        //And to implement the level2 cache,you have to add 2 dependencies in the pom.xml file:JCACHE and EHCACHE
        //And in the Laptop class,add the Annotation:@Cacheable and after that it will fire only a single select query and that means that the level 2 cache has been implemented successfully
        //and in case after doing all of this stuff,we have to add certain configurations in the Hibernate.cfg.xml file as show in the screenshot
        //SEE THE SCREENSHOT.
//        t.commit();
//        session.close();
//        session1.close();
//        sf.close();

        //How many sessions can we commit using a single transaction?
        //Only one.
        //A Transaction in Hibernate is bound to a single Session. You cannot use one transaction to commit across multiple sessions.
        //Why?
        //A Transaction is obtained from a session:
        //java
        //Session session = factory.openSession();
        //Transaction tx = session.beginTransaction(); // tx belongs to THIS session only
        //The transaction wraps the JDBC connection of that specific session. It has no awareness of any other session.
        //What happens if you try?
        //java
        //Session session1 = factory.openSession();
        //Session session2 = factory.openSession();
        //Transaction tx = session1.beginTransaction();
        //session1.persist(laptop1);
        //session2.persist(laptop2); // session2 has its OWN separate transaction
        //tx.commit(); // only commits session1's work, session2 is unaffected
        //session2 runs independently — it has its own implicit or explicit transaction.
        //The correct relationship is:
        //SessionFactory
        //    └── Session 1  →  Transaction 1
        //    └── Session 2  →  Transaction 2
        //    └── Session 3  →  Transaction 3
        //One Session → One Transaction at a time
        //One Transaction → One Session only
        //If you need multiple operations in one atomic unit:
        //Do them within the same session and same transaction:
        //java
        //Session session = factory.openSession();
        //Transaction tx = session.beginTransaction();
        //session.persist(laptop1); // ✅ both in same session
        //session.persist(laptop2); // ✅ same transaction covers both
        //tx.commit();
        //session.close();
}
}
