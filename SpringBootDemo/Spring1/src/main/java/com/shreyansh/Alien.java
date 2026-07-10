package com.shreyansh;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Alien
{
    //@Value in @Component:
    //We can initialize ths age variable as follows:
    //private int age=31;
    //that is one way
    //the other way is by using the @Value Annotation as shown below:
    //@Value("31")
    //private int age;
    //but what is the difference between them?
    //in the first way,we are hard coding the values
    //but if we use the Annotation like @Value,basically we can inject this value from outside the code(like from the property files)
    private int age;
//    private Laptop lap;//here now it is initially null,so when you run a.code() we will get null pointerexception
    //so we have to get the Object(Bean) of the Laptop class and assign it to the reference variable lap
    //Laptop bean is already created in the IOC container,we just have to assign it
    //and for that we need to have the getter/setter for the lap reference variable
    //and we need to use the "ref" property in the spring.xml file
    public Alien()
    {
//      System.out.println("Alien created");
    }
    //Constructor Injection:
    //We have a constructor which takes the int age as the parameter and now how do we assign this?
    //and to assign this,we have to use constructor-arg in the spring.xml file
//    public Alien(int age)
//    {
//        this.age = age;
//    }
    //but what if we have a constructor which takes two parameters:
    //Now,how are we going to assign this?
    //and for that we have to use another constructor-arg in the spring.xml file
//    public Alien(int age,Laptop lap)
//    {
//        this.age=age;
//        this.lap=lap;
//    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
//        System.out.println("Setter called");
        this.age = age;
    }

//    public Laptop getLap() {
//        return lap;
//    }
//
//    public void setLap(Laptop lap) {
//        this.lap = lap;
//    }
//
//    public void code()
//    {
//        lap.compile();
//        System.out.println("Coding...");
//    }

    //Autowiring:
    //We have created an instance variable of the interface Computer:
//    private Computer comp;
//
//    public Computer getComp() {
//        return comp;
//    }
//
//    public void setComp(Computer comp) {
//        this.comp = comp;
//    }
//
//    public void code()
//    {
//        comp.compile();
//        System.out.println("Coding...");
//    }

    //Autowiring in ComponentScan:
    @Autowired//we are telling to the spring to go to the container and ou will find the comp object created over there and inject it over here
    @Qualifier("desktop")//in case of confusion ,we can use @Qualifier Annotation.Write @Qualifier only where you have written @Autowire(setter/constructor/field injection)and the bean name is your class name with the first letter of the name in small letter
    //and also we can change the name our bean like:@Component("com2")
    //but this confusion can also be removed using:@primary(just write @primary below @Component of the class (see Laptop.java))
    //but what will happen if I use @primary and @Qualifier together?
    //in this case,it will take @Qualifier wala bean i.e. @Qualifier is preferred over @primary

    //@Autowired is injecting the dependencies
    //and injection can be done in three levels:
    //1)field injection(implemented by using @Autowired as above)
    //2)constructor injection(implemented by using @Autowired by writing @Autowired above a constructor which takes the object of the Computer as a parameter)
    //3)setter injection(implemented by using @Autowired by writing @Autowired above a setter(setCom) which takes the object of the Computer as a parameter)

    private Computer comp;

    public Computer getComp() {
        return comp;
    }

    public void setComp(Computer comp) {
        this.comp = comp;
    }

    public void code()
    {
        comp.compile();
        System.out.println("Coding...");
    }
}
