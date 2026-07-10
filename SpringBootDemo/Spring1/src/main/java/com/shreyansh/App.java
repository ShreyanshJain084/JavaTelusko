package com.shreyansh;

import com.shreyansh.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
@Configuration
public class App 
{
    public static void main( String[] args )
    {
        //--------------------SPRING FRAMEWORK-------------------------------------------------------
        //Creating the Object manually:
//        Alien a=new Alien();
//        a.code();//Coding...

        //But how do we create the Object using Spring?
        //Add the Spring dependencies
        //We have to tell the Spring to create the IOC container using ApplicationContext and there are two ways of doing this:1)BeanFactory 2)ApplicationContext

        //ApplicationContext helps you to create the container and also to get the objects from the container.It provides all the features of BeanFactory and also some of the additional features as well

//        ApplicationContext context= new ClassPathXmlApplicationContext();//(This is XML based configurations) Basically to configure the Spring project,we have three types of Configurations:1)XML based configurations 2)JAVA based configurations 3)Annotations based configurations
//        Alien obj=(Alien)context.getBean("alien");
//        obj.code();//this line will give error because Spring is expecting us to create the bean,so we have to tell the Spring that you have to create the beans for us
        //and that can be done in three ways as defined above(1)XML based configurations 2)JAVA based configurations 3)Annotations based configurations) and since we are using the ClassPathXMLBased Configuration,we need to create a xml file in the classPath of th Project(resources folder)

//        ApplicationContext context= new ClassPathXmlApplicationContext("spring.xml");//In the above line,we created the Spring container and the configuration of that container is mentioned in spring.xml and now the Spring knows what are all the classes and the objects,the Spring needs to create for you
//        Alien obj=(Alien)context.getBean("alien");//this returns an Object and so we have to typecast it
//        obj.code();
        //This configuration is done only once for the project

        //But where is the Object been created?is it when we are calling the getBean() method or when we are are using ClassPathXMLApplicationContext?
        //to find out what we can do is we can create a constructor in the alien class because whenever a new object is created then the constructor is called
//        ApplicationContext context= new ClassPathXmlApplicationContext("spring.xml");//Object is created here
        //and that means the above line has three functions:1)to create the IOC container 2)to get the objects from the container 3)to look into the configuration file and to create the beans for all the classes which have <bean> tag in the spring.xml file
        //Also,Spring creates objects only for those classes which have <bean> tag and it does not create the beans for normal classes without having the <bean> tag in the spring.xml file
        //Also,Spring creates beans for all the <bean> in the spring.xml file even if we have different ids for the same class
//        Alien obj=(Alien)context.getBean("alien");
//        obj.code();

        //------------------------------SCOPES OF BEANS------------------------------------------
//        ApplicationContext context= new ClassPathXmlApplicationContext("spring.xml");
        //Now,suppose in the spring.xml,we have onle one bean with id=alien1,and now if I call getBeans() method two times,then it will create two objects or only one object?
//        Alien a1=(Alien) context.getBean("alien1");
//        Alien a2=(Alien) context.getBean("alien1");
        //We can see that "Alien created" is printed only once
        //and that can be proved by taking a instance field in the Alien class:
//        Alien a1=(Alien) context.getBean("alien1");
//        a1.age=21;
//        System.out.println(a1.age);
//        Alien a2=(Alien) context.getBean("alien1");
//        System.out.println(a2.age);
        //So,here a1.age=a2.age=21 that means only two different references are created and the object is created only once in the IOC container and the same object is referenced by the two different references
        //and the reason is because in the spring.xml,we have created the bean only once
        //and this is happening because of the scope of the bean
        //there are several types of scopes:1)singleton 2)prototype 3)session 4)request
        //and by default,singleton scope is there and that means in our app,only one bean will be there for a class and it doesn't matter how many times you have called the getBean() method
        //but what if we want that every time we call the getBean() method then a new bean is created everytime and for that we have to change the scope to prototype in the spring.xml file:
        //<bean id="alien1" class="com.shreyansh.Alien" scope="prototype"></bean>
        //and for prototype scope,suppose we do not call getBean() method for Alien,then no bean is created in the IOC container
        //in case of singleton scope,when we load the app,it will load the container and the beans will be created in the IOC container
        //but in case of prototype scope,the bean will be created in the IOC container only when you say getBean() method

        //----------------------------SETTER INJECTION----------------------------------------------------
        //Now,suppose the Alien class has a private field(instance variable named age) and to assign value to that we can do it in the class itself or we can use the setter/getter methods
        //but,hhow could we do that using Spring?
        //and for that we use the setter injection as follows:
        //<bean id="alien1" class="com.shreyansh.Alien">
        //    <property name="age" value="21"></property>
        //</bean>
        //And this value is assigned while creating the object.While creating the object(bean), the spring calls the setter method and sets the value.
//        ApplicationContext context= new ClassPathXmlApplicationContext("spring.xml");
//        Alien a1=(Alien) context.getBean("alien1");
//        System.out.println(a1.getAge());//21

        //Now,this was the case of the primitive value
        //What if we have an instance variable of another class,say Laptop,basically we have a reference of the Laptop class in the alien class,how do we assign value or reference to that?
        //and that can be done with the help of the "ref" property
        //First,we have a laptop class in which we have a method named compile
//        ApplicationContext context= new ClassPathXmlApplicationContext("spring.xml");
//        Alien a1=(Alien) context.getBean("alien1");
//        a1.code();//Compiling...
//                  //Coding...


        //--------------------CONSTRUCTOR INJECTION---------------------------------------------------
        //So far,we have been passing the values to the instance variables using the getter/setter(this is mostly used when we have created the object and later we want to initialize the instance variables)
        //but we can also use Constructor injection as well(this is used when we want to initialize the instance variables at the time of creating the object)
        //So for constructor injection,we have a constructor in the Alien class which takes only the age as the parameter to be assigned
//        ApplicationContext context= new ClassPathXmlApplicationContext("spring.xml");
//        Alien a1=(Alien) context.getBean("alien1");
//        System.out.println(a1.getAge());//21
//        a1.code();//Compiling...
        //Coding...
        //AAGE KI SAARI KAHANI spring.xml AUR Alien.java MEIN H

        //-------------------------------AUTOWIRING---------------------------------------------------------
        //Now,we are creating an interface name Computer and the Laptop and the Desktop classes will be implementing this particular interface
        //and this Computer interface has a method named compile();
//        ApplicationContext context= new ClassPathXmlApplicationContext("spring.xml");
//        Alien a1=(Alien) context.getBean("alien1");
//        System.out.println(a1.getAge());//21
//        a1.code();//Compiling...

        //----------------------------GET-BEAN BY TYPE
//        ApplicationContext context= new ClassPathXmlApplicationContext("spring.xml");
//        Alien a1=(Alien) context.getBean("alien1");
//        if we do not want to typecaste,we can use the below syntax as well:
//        Alien a1=context.getBean("alien1", Alien.class);
        //Also,it is not mandatory to write the id in the getBean() method
        //we can get the Bean using getBean() by type as well:
        //and for that we have to remove the id of the Desktop bean from the spring.xml file(<bean class="com.shreyansh.Desktop" lazy-init="true"></bean>)
//        Desktop d1=context.getBean(Desktop.class);
//        d1.compile();//Compiling...

        //but what if we have two or more than two beans with the same type:
//        Computer comp=context.getBean(Computer.class);//here in this case ,we will get error because we have got two beans(Desktop and Laptop both are Computers)
        //so to resolve this issue,we have to use primary="true" in the spring.xml(<bean id="comp1" class="com.shreyansh.Laptop" primary="true"></bean>)
//        Computer comp=context.getBean(Computer.class);
//        comp.compile();//Compiling using the Laptop...

        //------------------------------INNER BEANS-------------------------------------------
        //SEE THE spring.xml file

        //------------------------------------JAVA BASED CONFIGURATION--------------------------------------
//        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);//It is the same IOC container like ClassPathXMLBased container,just the way of communicating with that container is changed
//        Desktop dt=context.getBean(Desktop.class);//Getting the bean by Type
//        Desktop dt1=context.getBean("comp2",Desktop.class);//Getting the bean by Name of the bean(bean id)
//        dt1.compile();//Compiling using the Desktop...

        //Scope of bean:
        //Here we are creating two Desktop objects by creating two different objects in the IOC container by using :@Scope("prototype") in AppConfig.java
//        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
//        Desktop dt1=context.getBean(Desktop.class);
//        Desktop dt2=context.getBean(Desktop.class);
        //Output:
        //Desktop Object created...
        //Desktop Object created...

        //-----------------------------AUTOWIRING-----------------------------------------------------
//        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
//        Alien a=context.getBean(Alien.class);
//        System.out.println(a.getAge());
//        a.code();


        //-----------------------------ANNOTATION BASED CONFIGURATION---------------------------------
        //Now,we have made the configurations using ClassPathXMLBased and Java Based but we find there is a lot of things to do and we have to write the code for creating the beans
        //So,we need somewhat shortcut and so we use Annotations based configurations
        //Also,we have nowhere mentioned on the classes that we are using the Spring and so we can use the @Component on top of each class for which we want to specify that this particular class objects are created and managed by the Spring
        //and by doing this we do not have to write anything in the spring.xml file and the AppConfig file
        //i.e.we can delete those files
        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
        Alien a=context.getBean(Alien.class);
        System.out.println(a.getAge());
        a.code();
        //The above code will give you error because we are making the configuration using AppConfig.class file and so spring will go to the AppConfig file and try to create the beans for use but there are no beans defined
        //even if we have mentioned @Component above each class even then the Spring has no idea to go to each of the class
        //so we have to tell the spring that I am not writing the bean definition in the spring.xml file and I am writing @Componenet above each class
        //and to talk to the Spring we use @ComponentScan
        //but this will give the following error:
        //Cannot invoke "com.shreyansh.Computer.compile()" because "this.comp" is null
        //This is because Spring is creating the Alien object with the default value for the age and comp
        //So,this error can be removed by @Autowire in Alien.java file(SEE IN Alien.java file)
        //but even then there will be the following error:
        //No qualifying bean of type 'com.shreyansh.Computer' available: expected single matching bean but found 2: desktop,laptop
        //because we are getting two Objects of type Computer(Laptop and Desktop)
        //So,this confusion can be removed by using the Annotation @Qualifier(SEE Alien.java)
        //Scope in @Component:
        //Use @Scope("prottotype") at the top of the class to change the scope of the class(bean)
//        System.out.println( "Hello World!" );
    }
}
