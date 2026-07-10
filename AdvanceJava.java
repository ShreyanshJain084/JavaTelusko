// abstract class Car
// {
//     //Before Abstract:
//     // public void drive()
//     // {

//     // }
//     //Now suppose I want only to declare the drive method and not to implement it 
//     //and for that purpose we have the abstract keyword.
//     public abstract void drive();//only dclaring the method.Now,since we have only the delared method,we need someone to implement it
//     //and for that purpose we have that child class must implement all the abstract methods of the parent class.
//     //Also,when a method inside a class is declared as abstract then that class must also be declared as abstract and there must
//     //be someone who extends this abstract class in order to override these abstract methods
//     public void playMusic()
//     {
//         System.out.println("Playing Music");
//     }
//     //if a method is abstract then that class must be declared as an abstract class but if a class is an abstract class
//     //then it is not necessary to have only abstract methods in that class
//     //they can have only non-abstract,only abstract,or both types of methods.
// }
// class WagonR extends Car
// {
//     //Extending classes must overrride all the abstract methods of the classes to which they are extending
//     public void drive()
//     {
//         System.out.println("Driving...");
//     }
// }
// class Outer
// {
//     int age;
//     public void show()
//     {
//         System.out.println("In show...");
//     }
//     //Before static:
//     // class Inner
//     // {
//     //     public void config()
//     //     {
//     //         System.out.println("In config...");
//     //     }
//     // }
//     //After static:
//     static class Inner
//     {
//         public void config()
//         {
//             System.out.println("In config...");
//         }
//     }

// }
// class One
// {
//     public void show()
//     {
//         System.out.println("In show...");
//     }
// }
// class Two extends One
// {
//     public void show()
//     {
//         System.out.println("In Two show...");
//     }
// }
// abstract class Arg
// {
//     public abstract void show();
//     //Suppose there is one more abstract method:
//     public abstract void display();
// }
// interface A
// {
//    int age=25;
//    String name="Shreyansh";
//    void show();
//    void display();
// }
// class B implements A
// {
//     public void show() 
//     {
//       System.out.println("Hi");
//     }
//     public void display() 
//     {
//         System.out.println("Bye");
//     }
// }
// interface X
// {
//   void show();
//   void run();
// }
// interface Y extends X
// {
//   void play();
// }
// class Z implements Y
// {
//     public void show()
//     {
//        System.out.println("show");
//     }
//     public void run()
//     {
//         System.out.println("run");
//     }
//     public void play()
//     {
//         System.out.println("play");
//     }
// }
// abstract class Computer//or interface Computer
// {
// //    void code(){};
// //The whole purpose of this class is to just declare the method and that is why we can make this class as an abstract class
// //or an interface
//    public abstract void code();
// }
// class Desktop extends Computer
// {
//     public void code()
//     {
//         System.out.println("Code,Compile,Run:Faster...");
//     }
// }
// class Laptop extends Computer
// {
//     public void code()
//     {
//         System.out.println("Code,Compile,Run");
//     }
// }
// class Developer
// {
//     //Before Laptop class:
//     // public void code()
//     // {
//     //     System.out.println("Coding...");
//     // }

//     //After Laptop class:
//     // public void code(Laptop lap)
//     // {
//     //     lap.code();
//     // }
//     //After Computer class:
//     public void code(Computer comp)
//     {
//         comp.code();
//     }
// }
// enum Status{
//     Running, Failed, Pending, Success;//Named Constants
// }
// enum Laptop{
//     //these are the objects:    
//     Macbook(2000), XPS(3000), Surface, ThinkPad(4000);//Named Constants
//     //We are creating the objects in the same class itself and that is why we are creating private constructors and not 
//     //the public 
//     private int price;
//     private Laptop()
//     {

//     }
//     private Laptop(int price)
//     {
//         this.price=price;
//         System.out.println("in Laptop "+this.name());
//     }
//     public int getPrice() {
//         return price;
//     }
//     public void setPrice(int price) {
//         this.price = price;
//     }
// }
// @FunctionalInterface
// interface Port
// {
//     //Our intention is to create a functional interface but if I add two methods then also it will not show the error
//     //so we can use annotation here to specify the compiler that we are creating only a functional interface;
//     void show();
//     // void play();//error:Invalid '@FunctionalInterface' annotation; Port is not a functional interface
// }
// class Arg implements Port
// {
//     public void show()
//     {
//         System.out.println("In Arg show");
//     }
// }
// @FunctionalInterface
// interface RSA
// {
//    void show();
// }
// @FunctionalInterface
// interface Mex
// {
//    void show(int i,int j);
// }
// @FunctionalInterface
// interface USA
// {
//    int add(int a,int b);
// }
// class ShreyanshException extends Exception
// {
//     public ShreyanshException(String msg)
//     {
//        super(msg);
//     }
// }
// class L
// {
//     public void show() throws ClassNotFoundException
//     {
        // try
        // {
        // Class.forName("asd");//Unable to find the classjava.lang.ClassNotFoundException: asd
        // }
        // catch(ClassNotFoundException e)
        // {
        // System.out.println("Unable to find the class"+e); 
        // }

        // Class.forName("asd");
    // }
// }
// class Hi extends Thread
// {
//   public void run()
//   {
//     for(int i=1; i<=100; i++)
//     {
//        System.out.println("Hi");
//     }
//   }
// }
// class Hello extends Thread
// {
//   public void run()
//   {
//     for(int i=1; i<=100; i++)
//     {
//        System.out.println("Hello");
//     }
//   }
// }
// class Hi extends Thread
// {
//   public void run()
//   {
//     for(int i=1; i<=100; i++)
//     {
//        System.out.println("Hi");
//        try
//        {
//         Thread.sleep(19);
//        }
//        catch(InterruptedException e)
//        {

//        }
//     }
//   }
// }
// class Hello extends Thread
// {
//   public void run()
//   {
//     for(int i=1; i<=100; i++)
//     {
//        System.out.println("Hello");
//        try
//        {
//         Thread.sleep(19);
//        }
//        catch(InterruptedException e)
//        {
        
//        }
//     }
//   }
// }
// class Boom implements Runnable
// {
//     public void run()
//     {
//         for(int i=1; i<=100; i++)
//         {
//             System.out.println("Boom");
//             try
//             {
//                 Thread.sleep(19);
//             }
//             catch(InterruptedException e)
//             {
                
//             }
//         }
//     }
// }
// class Beer implements Runnable
// {
//     public void run()
//     {
//         for(int i=1; i<=100; i++)
//         {
//             System.out.println("Beer");
//             try
//             {
//                 Thread.sleep(19);
//             }
//             catch(InterruptedException e)
//             {
                
//             }
//         }
//     }
// }
// class Counter
// {
//     int counter=0;
//     public synchronized void increment()
//     {
//         counter++;
//     }
// }

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Stream;

// class Student
// {
//     int age;
//     String name;
//     public Student(int age,String name)
//     {
//         this.age=age;
//         this.name=name;
//     }
//     @Override
//     public String toString() {
//         return "Student [age=" + age + ", name=" + name + "]";
//     }
    
// }
//After implementing the Comparable interface:
//If we want to give the power to the class itself to compare the object to itself,we can use Comparable interface there
// class Student implements Comparable<Student>
// {
//     int age;
//     String name;
//     public Student(int age,String name)
//     {
//         this.age=age;
//         this.name=name;
//     }
//     @Override
//     public String toString() {
//         return "Student [age=" + age + ", name=" + name + "]";
//     }
//     @Override
//     public int compareTo(Student that) 
//     {
//         if(this.age>that.age)
//             {
//                 return 1;
//             }
//             return -1;
//     }
    
// }
class Person
{
    String name;
    int age;
    public Person()
    {

    }
    public Person(String name)
    {
        this.name=name;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    @Override
    public String toString() {
        return "Person [name=" + name + ", age=" + age + "]";
    }
    
}
public class AdvanceJava 
{

   public static void main(String[] args) throws InterruptedException,IOException
   {
    
    //----------------------ABSTRACT KEYWORD---------------------------------------------
    ////Before Abstract:
    // Car obj=new Car();
    // obj.drive();
    // obj.playMusic();//Playing Music
    //After Abstract:
    // Car obj=new Car();//error:we cannot create the objects of the abstract classes but we can create the reference variables of 
    // the abstract classes
    // obj.drive();
    // obj.playMusic();

//--------------------------INNER CLASS--------------------------------------------------
//When we have a class that is related to only the outer class and there is no any other use of that class outside of that class
//then there can be a class inside this outer class and that class is called as the inner class
//Also,when we compile the outer class then the .class files will be generated for both the classes i.e.Outer and Inner classes both
// Outer obj=new Outer();
// System.out.println(obj.age);//0
// Inner obj-new Inner();//error:Inner cannot be resolved to a type(because to create the object of the inner class,we need to have the object of the outer class)
// Inner obj1=obj.new Inner();//error:Inner cannot be resolved to a type
// Outer.Inner obj1=new Inner();//error:Inner cannot be resolved to a type
// Outer.Inner obj1=obj.new Inner();
// obj1.config();//In config...
//But if we make the inner class as static,then we do not need to have the object of the outer class in order to create the 
// object of the inner class as shown below(We cannot make the outer class as static):
// Inner obj=new Outer.Inner();//error:Inner cannot be resolved to a type
// Outer.Inner obj=new Outer.Inner();
// obj.config();//In config...

//--------------------------ANONYMOUS INNER CLASS--------------------------------------------------
//Suppose we have a class named One(shown above) and inside that we have a method and I want to change the implementation
//of that method then one way of doing that is to create a new class Two(shown above) which extends the One class and overrides
//that method 
//but suppose we only want to do that only once and it is not beneficiary to create an entire new class only for one single time use
//In that case we use Anonymous inner class as shown below:
    //  One obj=new One()//Anonymous Inner class because it is inside the outer AdvanceaJava class and it has no name
    //  //Also,.class file will be created something like this:AdvanceJava$1.class
    //  {
    //       public void show()
    //       {
    //         System.out.println("Its me Shreyansh...");
    //       }
    //  };
    //  obj.show();//Its me Shreyansh...

//------------------------------------------ABSTRACT AND ANONYMOUS INNER CLASS-----------------------------------------
//Suppose we have an abstract class and to use the abstract method of this class we have another class which extends this class
//and provides the implementation of all the abstract methods of the abstract class
//Now,suppose we want to use this abstract class only once,then it does not make sense to create a new child class whose sole
//purpose is to just provide the implementation to the abstract methods of the abstract class and to avoid that
//we can use the anonymouse inner class as shown below:
// Arg obj=new Arg()//here we are not creating the object of the abstract Arg class,we are creating the object of the Anonymous Inner class
// {
//     public void show()
//     {
//         System.out.println("In lalalal...");
//     }
//     public void display()
//     {
//         System.out.println("Bhaag ja yha se...");
//     }
// };
// obj.show();//In lalalal..
// obj.display();//Bhaag ja yha se...

//------------------------------------------------INTERFACES----------------------------------------------------------
//Suppose we have a class that only contains the abstract methods,then there is another way of implementing that class
//and that is done by using the interfaces
//Interfaces are just like which shows the path and at the end,you have to create the class in order to implement that path
//All the mehods of the interfaces are public and abstract by default
//We cannot create the object of an interface but we can create the reference variable of it
//The class which implements the interfaces must define all the methods of that interface otherwise that particular class
//will also be declared as the abstract class
//All the variables declared in an interface are final and static by default
//Since the variables declared in an interface are final,they must be initialized also
//Interfaces do not the theie own memory in the heap
//The class which implements the interfaces do not get the variables defined in the interfaces.
// A obj=new B();
// obj.display();//Bye
// obj.show();//Hi
// System.out.println(A.age);//25
//A class can extend multiple interfaces ,it is just that the class must implement all the declared methods of all the interfaces
//which it extends.
//An interface can extend another interface and the child interface has all the methods of the parent interfaces,we do not need to declare them again in the child interface
// X obj=new Z();
// obj.show();//show
// obj.run();//run
// obj.play();//error:The method play() is undefined for the type X
// Y obj=new Z();
// obj.show();//show
// obj.run();//run
// obj.play();//play

//------------------------------------------NEED OF AN INTERFACE-----------------------------------------------
//Before Laptop class:
    // Developer dev=new Developer();
    // dev.code();//Coding...

    //After Laptop class:
    // Laptop lap=new Laptop();
    // Developer dev=new Developer();
    // dev.code(lap);//Coding,Compile,Running,Debugging...

    //Now,suppose the company gave the developer Desktop to work but the Developer works only on Laptop
    //So that is the problem and to remove that problem we can use inheritance as shown below:
    
    //After Computer class:
    // Computer desk=new Desktop();
    // Computer lap=new Laptop();
    // Developer dev=new Developer();
    // dev.code(desk);//Code,Compile,Run:Faster...
    // dev.code(lap);//Code,Compile,Run

//-----------------------------------------ENUMS--------------------------------------------------------------
// int i=5;
    // Status s=Status.Running;
    // System.out.println(s);//Running
    // System.out.println(s.ordinal());//0
    // Status[] ss=Status.values();
    // for(Status s1:ss)
    // {
    //     System.out.println(s1);//Running
    //                            //Failed
    //                            //Pending
    //                            //Success
    // }
    // Status s=Status.Failed;
    // if(s==Status.Failed)
    // {
    //     System.out.println("BAD IDEA");//BAD IDEA
    // }
    // else if(s==Status.Running)
    // {
    //     System.out.println("KEEP IT GOING");
    // }
    // else if(s==Status.Pending)
    // {
    //     System.out.println("ATLEAST TRY");
    // }
    // else
    // {
    //    System.out.println("YOU MADE IT MAN");
    // }
    // switch(s)
    // {
    //     case Running:
    //         System.out.println("KEEP IT GOING");
    //         break;
    //     case Pending:
    //         System.out.println("ATLEAST TRY");
    //         break;
    //     case Failed:
    //         System.out.println("BAD IDEA");//BAD IDEA
    //         break;
    //     default:
    //         System.out.println("YOU MADE IT MAN");
    //         break;
    // }
    //Enum is a class and that means we can have our own variables,methods,constructors over there
    //but we an enum cannot be extended by some other classes
    //enums extend the Enum class and the Object class
    // System.out.println(s.getClass().getSuperclass());//class java.lang.Enum
    // Laptop lap=Laptop.Macbook;
    // System.out.println(lap+" : "+lap.getPrice());//Macbook : 2000
    // for(Laptop lap1:Laptop.values())
    // {
    //    System.out.println(lap1+" : "+lap1.getPrice());//Macbook : 2000
    //                                                   //XPS : 3000
    //                                                   //Surface : 0
    //                                                   //ThinkPad : 4000
    // }

//--------------------------------------COMPLETE GUIDE TO ENUM-----------------------------------------------
// Enums in Java — Complete Guide

// What is an Enum?
// A special data type that represents a fixed set of constants.
// javaenum Day {
//     MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
// }

// Think of it as a class that has a fixed number of instances, created at class loading time.


// Basic Usage
// javaDay d = Day.MONDAY;
// System.out.println(d); // MONDAY

// Properties of Enum
// PropertyDetailImplicitly public static finalConstants are always static and finalImplicitly extends java.lang.EnumCannot extend any other classCan implement interfacesYes ✅Can have constructorsYes ✅ but always privateCan have fields & methodsYes ✅Can be declared inside a classYes ✅new keyword allowed❌ No — instances are pre-created

// Built-in Methods
// javaenum Day {
//     MONDAY, TUESDAY, WEDNESDAY
// }

// // 1. name() — returns constant name as String
// Day.MONDAY.name();        // "MONDAY"

// // 2. ordinal() — returns position (0-based)
// Day.MONDAY.ordinal();     // 0
// Day.TUESDAY.ordinal();    // 1

// // 3. valueOf() — returns enum constant from String
// Day d = Day.valueOf("MONDAY"); // Day.MONDAY

// // 4. values() — returns array of all constants
// Day[] days = Day.values();
// for(Day day : days) {
//     System.out.println(day); // MONDAY, TUESDAY, WEDNESDAY
// }

// // 5. compareTo() — compares by ordinal
// Day.MONDAY.compareTo(Day.WEDNESDAY); // negative value (0 < 2)

// Enum with Constructor and Fields
// javaenum Planet {
//     MERCURY(3.303e+23, 2.4397e6),
//     VENUS  (4.869e+24, 6.0518e6),
//     EARTH  (5.976e+24, 6.37814e6);

//     // fields
//     private final double mass;
//     private final double radius;

//     // constructor — always private
//     Planet(double mass, double radius) {
//         this.mass = mass;
//         this.radius = radius;
//     }

//     // method
//     public double getMass() { return mass; }
//     public double getRadius() { return radius; }
// }

// // Usage
// System.out.println(Planet.EARTH.getMass());   // 5.976E24
// System.out.println(Planet.EARTH.getRadius()); // 6378140.0

// Enum with Abstract Methods
// Each constant can have its own implementation:
// javaenum Operation {
//     ADD {
//         @Override
//         public int apply(int a, int b) { return a + b; }
//     },
//     SUBTRACT {
//         @Override
//         public int apply(int a, int b) { return a - b; }
//     },
//     MULTIPLY {
//         @Override
//         public int apply(int a, int b) { return a * b; }
//     };

//     // abstract method
//     public abstract int apply(int a, int b);
// }

// // Usage
// System.out.println(Operation.ADD.apply(5, 3));      // 8
// System.out.println(Operation.SUBTRACT.apply(5, 3)); // 2
// System.out.println(Operation.MULTIPLY.apply(5, 3)); // 15

// Enum Implementing Interface
// javainterface Describable {
//     String getDescription();
// }

// enum Season implements Describable {
//     SUMMER, WINTER, SPRING, AUTUMN;

//     @Override
//     public String getDescription() {
//         return "Season: " + this.name();
//     }
// }

// // Usage
// System.out.println(Season.SUMMER.getDescription()); // Season: SUMMER

// Enum in Switch Statement
// javaDay d = Day.MONDAY;

// switch(d) {
//     case MONDAY:
//         System.out.println("Start of week!");
//         break;
//     case FRIDAY:
//         System.out.println("End of week!");
//         break;
//     default:
//         System.out.println("Midweek");
// }

// EnumSet — Collection for Enums
// javaimport java.util.EnumSet;

// EnumSet<Day> weekend = EnumSet.of(Day.SATURDAY, Day.SUNDAY);
// EnumSet<Day> weekdays = EnumSet.range(Day.MONDAY, Day.FRIDAY);

// System.out.println(weekend);  // [SATURDAY, SUNDAY]
// System.out.println(weekdays); // [MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY]

// EnumMap — Map with Enum Keys
// javaimport java.util.EnumMap;

// EnumMap<Day, String> schedule = new EnumMap<>(Day.class);
// schedule.put(Day.MONDAY, "Gym");
// schedule.put(Day.FRIDAY, "Movies");

// System.out.println(schedule.get(Day.MONDAY)); // Gym

// Types of Enums
// TypeDescriptionSimple EnumJust constants, no fields or methodsEnum with FieldsHas instance variables and constructorEnum with MethodsHas regular methodsEnum with Abstract MethodsEach constant has its own implementationEnum implementing InterfaceFollows a contract

// Key Rules to Remember
// ✅ Enum constructor is always private
// ✅ Enum implicitly extends java.lang.Enum
// ✅ Enum constants are public static final
// ✅ Can have fields, methods, constructors
// ✅ Can implement interfaces
// ❌ Cannot use new keyword
// ❌ Cannot extend another class
// ❌ Constructor cannot be public or protected

// Why Use Enums?
// Without EnumWith Enumint MONDAY = 0;Day.MONDAYNo type safetyFully type safeCan pass any intOnly valid Day values allowedHard to readSelf-documenting

// Enums are essentially special classes in Java — much more powerful than simple constants!
// Sonnet 4.6 Low

//-----------------------------------------ANNOTATIONS-----------------------------------------
//Annotations are basically the suplements which we provide to the compiler or the runtime.It is basically a metadata to the 
    //compiler or the runtime.It is used to communicate with the compiler.
    //use->overriding a method with a long method name and then while overriding placing a wrong method name
    //There are several annotations which work on different levels->for e.g.->class level,method level and variable level
    //There is also an Annotation named retention which is used to basically limit the use of an Annotation till compile level or
    //till the runtime

//------------------------------------TYPES OF INTERFACES------------------------------------
//SEE THE SCREENSHOT
//In an interface,we can only declare the methods but after java 8,we can declare the methods also
//Marker interfaces are used to update something to the compiler i.e. when we want to say to the compiler that please allow this
//for e.g->for serialization which means you can take the object and store the values of the object in the harddrive so that we can
//recreate this object later for e.g->playing a game and storing the current status of the character like health of the player
//in the harddrive so that we can close this game and the object will be deleted from the heap memory but later when we restart
//the game then the game restarts from the same position from where it was halted(this is k/a serialization and deserialization)
//and by default not every object has the permission for serialization so to give the permission,we need to create the marker
//interface

//-----------------------------------FUNCTIONAL INTERFACE(SAM->Single Abstract Method)------------------------------------
//We have created an interface name Port and another class named Arg which is implementing this interface
    //but we can also use the anonymous inner class as shown below:
    // Port obj=new Port()
    // {
    //     public void show()
    //     {
    //         System.out.println("In ano show");
    //     };
    // };
    // obj.show();//In ano show
    //In java 8,they made sure that java is no more verbose(specifying everything,making a detailed code)
    //and so they introduced a new feature in java 8 which is LAMBDA EXPRESSION
    //and we can use the Lambda Expression only with the functional interfaces

//------------------------------------LAMBDA EXPRESSION-------------------------------------------------------------------
//Lambda expression says we just simplify the anonymous inner class
// RSA obj=()->//Lambda expression
    //    System.out.println("In lambda expression show");
    // obj.show();//In lambda expression show
    // Mex obj=(i,j)->System.out.println("Mexico won");
    // obj.show(4, 5);//Mexico won
// USA obj=(num1,num2)->{return num1+num2;};//first way
    // USA obj=(num1,num2)->num1+num2;//second way
    // int r=obj.add(5, 1);
    // System.out.println(r);//6

//--------------------------------------EXCEPTION------------------------------------------------------------------------
//Types of errors:
//1)Compile time errors->syntactical errors(spelling mistake)(error given at compile time by the compiler)
//2)Runtime errors->also k/a exceptions,suddenly the code stops working so what we can restart the application
//but suppose the application is critical like aeroplane softwares which should not be halted in between
//and therefore the execution of the program should not be halted and therefore we need to handle the exceptions
//e.g.->fileNotFoundException
//3)Logical errors->everything is working fine,there are no compile time or the runtime errors but you are not getting the desired
//output(also k/a bugs,corrected by the testing of the code)
//Exceptions are something which we can and we should handle but we cannot handle the errors
//When the errors hit,it will simply stop the execution
//Unchecked exceptions are not necessary to handle but checked exceptions must be necessarily handled 

//------------------------------------EXCEPTION HANDLING USING TRY-CATCH------------------------------------------------
//Statements are of two types->normal statements and the critical statements(real life e.g.->child on street)
// int i=5;
// int j=0;
// j=18/i;//If we place this statement here and also in the try block then there will also be this msg:
//Exception in thread "main" java.lang.ArithmeticException: / by zero
// System.out.println(j);
//Exception in thread "main" java.lang.ArithmeticException: / by zero
//i.e.the program is halted and therefore we need to handle the exception and that can be done by placing the critical statements
//in a separate block k/a try block(normal statements can also be placed inside the try block)
// try
// {
//   j=18/i;
// }
// catch(Exception e)//whenever there is an exception java will throw it as an object and we need to catch that object and handle it(this block only gets executed whenever there is an exception)
// {
    //  System.out.println("Exception is caught...hurray");
// }
// System.out.println(j);
// System.out.println("Program Terminated");
//if i==0:
//Exception is caught...hurray
// 0
// Program Terminated

////if i==5:
// 3
// Program Terminated

//---------------------------------------MULTIPLE CATCH BLOCKS-----------------------------------------------------
// int i=2;
// int j=0;
// int[] arr=new int[5];
// String str=null;
// try
// {
//   j=18/i;
//   System.out.println(str.length());
//   System.out.println(arr[6]);
//   //Whenever there is an exception occurs in the try block,then all the below statements will not be executed
// }
// catch(ArithmeticException e)
// {
//   System.out.println("ERROR: "+e);
// }
// catch(ArrayIndexOutOfBoundsException e)
// {
//     System.out.println("ERROR: "+e);
// }
// catch(Exception e)
// {
//     System.out.println("ERROR: "+e);
// }
// System.out.println(j);
// System.out.println("BYE");
// }    

//-------------------------------------------THROW----------------------------------------------------
    //Throw keyword is used to throw the exception
    // int i=1;
    // int j=0;
    // try
    // {
    // j=18/i;
    //Suppose we have two databases:primary and secondary and it may happen that the primary database is not working
    //so we want that whenever there is any error in the primary database then the data is received from the secondary database
    //and for that purpose we want to call the catch() block explicitely
    // if(j==0)
    // {
    //     throw new ArithmeticException("HI");
    // }
    // }
    // catch(ArithmeticException e)
    // {
    // System.out.println("ERROR: "+e);//ERROR: java.lang.ArithmeticException: HI
    //                                 //18
    //                                 //BYE
    // }
    // catch(Exception e)
    // {
    //     System.out.println("ERROR: "+e);
    // }
    // System.out.println(j);
    // System.out.println("BYE");

//----------------------------------------------CUSTOM EXCEPTION----------------------------------------------
// int i=20;
//     int j=0;
//     try
//     {
//       j=18/i;
//       if(j==0)
//       {
//         throw new ShreyanshException("HELLO BADASS>>>>");//this msg is really going to the String msg in the parameter
//         //but it is not showing in the exception message in the output because the message in the output is given by the Exception 
//         //class and hence we need to pass this message to the Exception class using the super keyword
//         //Output://ERROR: ShreyanshException: HELLO BADASS>>>>
//                  //
//                  //BYE
//       }
//     }
//     catch(ShreyanshException e)
//     {
//         System.out.println("ERROR: "+e);
//     }
//     catch(Exception e)
//     {
//         System.out.println("ERROR: "+e);
//     }
//     System.out.println(j);
//     System.out.println("BYE");

//-----------------------------------------THROWS----------------------------------------------------------
//    static
//    {
//     System.out.println("CLASS LOADED...");
//    }
// L obj=new L();
    // obj.show();//CLASS LOADED...(Because of AdvanceJava class and not because of the class asd)
               //Unable to find the classjava.lang.ClassNotFoundException: asd

    //    L obj=new L();
    //    try
    //    {
    //      obj.show();
    //    }
    //    catch(ClassNotFoundException e)
    //    {
    //      e.printStackTrace();//basically it will prints the entire stack which function iscalling which function
    //      //so that we can know because of which function call the Exception has been arised. 
    //    }

    // Class.forName("AdvanceJava");//error:Unhandled exception type ClassNotFoundException
    //this is a checked exception and so we have to handle this exception and so we need to use the try-catch block
    //First Way:
    // try
    // {
    //    Class.forName("asd");//Unable to find the classjava.lang.ClassNotFoundException: asd
    // }
    // catch(ClassNotFoundException e)
    // {
    //    System.out.println("Unable to find the class"+e); 
    // }

    //Second Way:
    //Using the try catch in another class

    //Third Way:
    //Not using the try catch in another class but passing the Exception using the throws keyword

//-----------------------------------INPUT FROM THE USER---------------------------------------------------
//println method belongs to PrintStream class
//out is an object of the PrintStream class:public static final PrintStreamout=null; in the System class
//public static fina InputStream in=null;->for input
//System.in.read();->returns an int value(ASCII value for the input that you enter),throws a IOException(checked),It reads only one
//character at a time,so in 55 as an input,it reads only 5
// System.out.println("HI");
// int num=System.in.read();
// System.out.println(num);
//BufferedReader is a class which works with I/O which belongs to the package java.io
// InputStreamReader in=new InputStreamReader(System.in);
// BufferedReader bf=new BufferedReader(in);//BufferedReader can take the input from the file,network
//BufferedReader is a resource
// int num=bf.readLine();//error:readLine() gives you the string
// int num=Integer.parseInt(bf.readLine());    
// System.out.println(num);//81238
// bf.close();//to close the resources(If you are using a resource then one no one else can use it,so free the resources after the use)
//Other way of taking the input from the User:
// Scanner sc=new Scanner(System.in);//(System.in is telling from where you are taking the input like from a file or a console or from where)
// int num=sc.nextInt();
// System.out.println(num);//12124124

//----------------------------------------TRY WITH FINALLY AND TRY WITH RESOURCES--------------------------------------------
//If you want to write a try block without a catch block then use the finally().
//If you do not want to handle the exception,use finally
//Sometimes we want to execute something whether we get the exception or not.
//Finally block will be executed irrespective of the exception
// int i=2;
// int j=0;
// try
// {
//   j=18/i;
//   System.out.println("Shreyansh");
// }
// catch(Exception e)
// {
//   System.out.println("HI ITS ME...");
// }
// finally
// {
//     System.out.println("Portugal is going to win FIFA 2026..");//Portugal is going to win FIFA 2026.. (always in the output)
// }
//Finally makes sense whenever we want to close the resource:
// int num=0;
// BufferedReader bf=null;
// try
// {
//    InputStreamReader in=new InputStreamReader(System.in);
//    bf=new BufferedReader(in);
//    num=Integer.parseInt(bf.readLine());
//    System.out.println(num);
//    //Now,to close the resource(bf) here ,we need to write two statements:one when the exception occurs and one when the exception
//    //does not occur
//    //instead we can close the resource in the finally() block
// }
// finally
// {
//    //Whenever we wnat to close the connection or close the resource,always use the finally() block
//    bf.close();
// }

//TRY WITH RESOURCES:
// int num=0;
// try(BufferedReader bf=new BufferedReader(new InputStreamReader(System.in)))//Creating the object in the try itself
// {
//    num=Integer.parseInt(bf.readLine());
//    System.out.println(num);
//    //Now,to close the resource(bf) here ,we need to write two statements:one when the exception occurs and one when the exception
//    //does not occur
//    //instead we can close the resource in the finally() block
// }
//Advantage of try with resources:
//Once the try gets over,the resource(bf) gets closed automatically(because of Autocloseable interface)



//--------------------------------------------THREADS----------------------------------------------------------
//So, Java Heap Memory → RAM ✓
// Java Heap Memory → ROM ✗
//When we run a software then it runs on the OS and it is executed/computed with the help of the CPU
//Now,suppose when we have multiple softwares running at the same time then they can also be run on the OS at the same time
//that is k/a MULTITASKING
//and there comes the concept of time-sharing which means OS is allocated to each software for a specific amount of time
//and then the OS is allocated to a different software
//But inside a single software, we can have multiple taks running e.g->editor(error,suggestions),video game(multiple players)
//Each subtask is performed by an individual thread
//So,we can say that thread is a lightweight,smallest unit of a task,and multiple threads within the same task share the memory
//and the other resources simultaneously
//And we can run mutliple threads at the same time
//When we are buliding a software then it is not necessary that we create multiple threads everytime,sometimes the framework
//which we use creates the multiple threads for us
//Before Extending the Thread class:
    // Hi obj1=new Hi();//these are normal objects and if we want to create threads,then we need to extend the Threads class
    // Hello obj2=new Hello();//these are normal objects and if we want to create threads,then we need to extend the Threads class
    // obj1.show();
    // obj2.show();

    //After Extending the Thread class:
    // Hi obj1=new Hi();//these are normal objects and if we want to create threads,then we need to extend the Threads class
    // Hello obj2=new Hello();//these are normal objects and if we want to create threads,then we need to extend the Threads class
    // obj1.start();
    // obj2.start();
    //We have multiple cores in our CPU and at one time we can execute that many no of threads equal to no of cores
    //and there is a scheduler which schedules the different threads to each of the core

    //Now,we want that print 1 Hi and 1 Hello 
    //but we cannot control our scheduler but we can suggest priority to the scheduler and it is not guranteed that
    //if we have assigned a higher priority to a thread then scheduler will always execute that thread first
    //we are just only suggesting and for that we can use priority(1 to 10,1 being the lowest and 10 being the highest)
    // System.out.println(obj1.getPriority());//5
    // obj1.setPriority(7);
    // System.out.println(obj1.getPriority());//7

    // obj1.setPriority(Thread.MAX_PRIORITY);
    ///But still we are not able to do that so we can also use sleep()
    // obj1.start();
    // try
    // {
    //    Thread.sleep(2);
    // }
    // catch(InterruptedException e)
    // {

    // }
    // //Now,it is printing hi 1 time and hello 1 time
    // obj2.start();
    // System.out.println(obj1.getPriority());//10

    //Now,suppose the two classes (Hi and Hello) want to extend one more class then they cannot since java does not support multiple
    //inheritance.So,creating a thread by extending the Thread class is not a good idea
    //Second way of creating the Thread:
    //We can implement the Runnable interface
    //We have created two classes(Boom and Beer) and both these classes are implementing the Runnable interface
    // Boom obj1=new Boom();
    // Beer obj2=new Beer();
    // obj1.start();//error(because start belongs to the Thread class and not to the Runnable interface)
    // obj2.start();//error(because start belongs to the Thread class and not to the Runnable interface)
    //Thread class implements the Runnable interface and the Runnable interface has the run() method

    // Thread t1=new Thread(obj1);//Thread class has multiple constructors and out of all those,one takes the object of the class which implemnts the Runnable interface
    // Thread t2=new Thread(obj2);//Thread class has multiple constructors and out of all those,one takes the object of the class which implemnts the Runnable interface

    // t1.start();
    // t2.start();
    //So,there are two ways of creating threds,the only difference is that when we creating the threads with the help of the
    //Runnable interface,it doesn't have the methods of the Thread class and hence we need to create the objects of the Thread 
    //class as well
    //Also,Runnable is a functional interface and so we can use the Lambda Expressiong as well:
    // Runnable obj1=new Runnable()
    // {
    //     public void run()
    // {
    //     for(int i=1; i<=100; i++)
    //     {
    //         System.out.println("Boom");
    //         try
    //         {
    //             Thread.sleep(19);
    //         }
    //         catch(InterruptedException e)
    //         {
                
    //         }
    //     }
    // }
    // };
    // Runnable obj2=new Runnable()
    // {
    //     public void run()
    // {
    //     for(int i=1; i<=100; i++)
    //     {
    //         System.out.println("Beer");
    //         try
    //         {
    //             Thread.sleep(19);
    //         }
    //         catch(InterruptedException e)
    //         {
                
    //         }
    //     }
    // }
    // };
    // Thread t1=new Thread(obj1);
    // Thread t2=new Thread(obj2);
    // t1.start();
    // t2.start();

    //Using LAMBDA EXPRESSION:
    // Runnable obj1=()->
    //  {
    //     for(int i=1; i<=100; i++)
    //     {
    //         System.out.println("Boom");
    //         try
    //         {
    //             Thread.sleep(19);
    //         }
    //         catch(InterruptedException e)
    //         {
                
    //         }
    //     }
    // };
    // Runnable obj2=()->
    //  {
    //     for(int i=1; i<=100; i++)
    //     {
    //         System.out.println("Beer");
    //         try
    //         {
    //             Thread.sleep(19);
    //         }
    //         catch(InterruptedException e)
    //         {
                
    //         }
    //     }
    // };
    // Thread t1=new Thread(obj1);
    // Thread t2=new Thread(obj2);
    // t1.start();
    // t2.start();

    //Race Condition:
    //Whenver we are working with multiple threads,it is always better to make the shared resources thread safe
    //thread safe means at one time only one thread can access the shared resources
    // Counter c=new Counter();
    // Runnable obj1=()-> 
    // {
    //     for(int i=1; i<=1000; i++)
    //     {
    //        c.increment();
    //     }
    // };
    // Runnable obj2=()-> 
    // {
    //     for(int i=1; i<=1000; i++)
    //     {
    //        c.increment();
    //     }
    // };
    // Thread t1=new Thread(obj1);
    // Thread t2=new Thread(obj2);
    // t1.start();
    // t2.start();
    // System.out.println(c.counter);//0 always(because the main method has started both the threads and then it has printed the value of the counter varaiable in between while the other two threads were already in betwen the execution and have not completed the execution yet)
    //So,we can use t1.join() and t2.join() as below:
    // t1.join();//join method allows the main method to wait for the other threads to come and join back again
    // t2.join();//join method allows the main method to wait for the other threads to come and join back again
    // System.out.println(c.counter);//Everytime we see different values
    //This is because both the threads are incrementing the same variable and it amy happen that both 
    //the threads are reaching to the shared variable at the same time and both the threads incremented the variable at the same time
    //so the increment should have been done twice but it was done only once because both the threads incremented it simultaneously
    //So,the value of the shared variable will always be <= 2000
    //And to avoid this race condition use the keyword:synchronized with the method signature
    //pubic synchronized void increment()->this increment will be called by only one thread at a time
    //System.out.println(c.counter);//2000(everytime)

//-----------------------------------COLLECTIONS--------------------------------------------------------
//Collection API->Concept
//Collection->Interface
//Collections->Class
//We can implement all the data structures using the arrays only but as a programmer we have to implement each data structure
//manually,what if we get certain classes in which all these data structures are in built and we do not have tow write the code
//from scratch and that is where comes the Collection API
//It includes all the data structures pre builat and several methods like sorting,storing key-value pairs,etc.
//Collection is an interface which belongs to the java.util package
//Since Collection is an interface we cannot create an object of it,but we can use the anonymous inner class concept
//but even then we have to implement all the methods of the Collection interface which is not possible
//instead we can create the objects of the classes which implements the Collection interface
//We do not have the indexing of the Collection interface that means we cannot use the index for loop
//Collection works with the Object
// Collection nums=new ArrayList();
// nums.add(4);
// nums.add(5);
// nums.add(1);
// nums.add(2);
// System.out.println(nums);//[4, 5, 1, 2](We can directly print the Collection unlike array)
// //Since Collection works with the Objects,we need to add the Object type (Wrapper classes) and that is where the concept of
// //generics is used
// for(int n:nums)//error(becuase we are storing the primitive values in the Collection interface which is not possible)
// {
//     System.out.println(n);
// }

// Collection<Integer> nums=new ArrayList();
// nums.add(4);
// nums.add(5);
// nums.add(1);
// nums.add(2);
// for(int n:nums)//error(becuase we are storing the primitive values in the Collection interface which is not possible)
// {
//     System.out.println(n);//4 5 1 2
// }

//but what will happen if we do not mention the Generics,let's see:
// Collection nums=new ArrayList();
// nums.add(4);
// nums.add(5);
// nums.add(1);
// nums.add(2);
// nums.add("5");
// for(Object n:nums)
// {
//     int num=(Integer)n;
//     System.out.println(2*num);
    //Output:
    //8
    //10
    //2
    //4
    //Exception in thread "main" java.lang.ClassCastException: class java.lang.String cannot be cast to class java.lang.Integer (java.lang.String and java.lang.Integer are in module java.base of loader 'bootstrap')
    //at AdvanceJava.main(AdvanceJava.java:1193)
    //This is a runtime exception and if we have used the Generics,then this would be a compile time error and not the runtime 
    //error
// }
//but Collection does not support the indexing and for that we can use the List as List supports the indexing
// List<Integer> nums=new ArrayList();
// nums.add(4);
// nums.add(1);
// nums.add(29);
// nums.add(34);
// System.out.println(nums.get(3));//34
// System.out.println(nums.indexOf(3));//-1
// System.out.println(nums.indexOf(34));//3

//SET->
//List does support multiple values 
    //Set supports only unique values
    //Set does not support indexes
    //We can use forEach loop directly with primitives in case of set
    //Set neither stores the values in the sorted order nor in the order in which they are inserted
    //If we want to have sorted order then use the TreeSet
    //We can also use the iterator
    // Set<Integer>st=new HashSet<>();//just use TreeSet here for sorted order
    // st.add(1);
    // st.add(121);
    // st.add(13);
    // st.add(15);
    // st.add(1900);
    // st.add(23);
    // for(int n:st)
    // {
        // System.out.println(n);
        //1
        //23
        //121
        //1900
        //13
        //15
    // }
    // Iterator<Integer>values=st.iterator();
    // while(values.hasNext())
    // {
    //     System.out.println(values.next());
    //     //1
    //     //23
    //     //121
    //     //1900
    //     //13
    //     //15
    // }

//-----------------------------MAP--------------------------------------------
    //Map is an interface which does not extend the Collection interface
    //Map stores the key,value pairs
    //We can directly print the Map and there is no concept of index there
    //Map does not store the key,value pairs in the sorted order or in the order in which they are inserted
    // Map<String,Integer>mp=new HashMap();
    // mp.put("Shreyansh",56);
    // mp.put("Shreyanshu",59);
    // mp.put("Shashank",83);
    // mp.put("Kapil",100);
    // System.out.println(mp);//{Shreyansh=56, Kapil=100, Shashank=83, Shreyanshu=59}
    // System.out.println(mp.get("Shreyanshu"));//59
    //Keys in a Map are unique and values can be duplicate
    //Therefore,Keys form a Set and the values form a List
    // System.out.println(mp.keySet());//[Shreyansh, Kapil, Shashank, Shreyanshu]
    // for(String key:mp.keySet())
    // {
    //     System.out.println(key+" "+mp.get(key));
    //     //Shreyansh 56
    //     //Kapil 100
    //     //Shashank 83
    //     //Shreyanshu 59
    // }
    //HashMap and HashTable are exactly the same with the only difference is that HashTable is Synchronized

//----------------------------------COMPARATOR AND COMPARABLE---------------------------------------------
// Comparator<Integer> comp=new Comparator<Integer>() //in case of Anonymous inner class,provide the generics on both the sides
// {
//    public int compare(Integer i,Integer j)
//    {
    //  if(i%10>j%10)
    //  {
        // return 1;//swap
    //  }
    //  return -1;
//    } 
// };
// List<Integer>ls=new ArrayList();
// ls.add(29);
// ls.add(93);
// ls.add(13);
// ls.add(47);
// Collections.sort(ls);//Collections is a class which belongs to the java.util package
// System.out.println(ls);//[13, 29, 47, 93]
//Now,if we want to write our own logic to compare then we can use the Comparator interface:
// Collections.sort(ls,comp);
// System.out.println(ls);//[13, 93, 47, 29](Sorting on the basis of the one's digit)
// Comparator<Student>comp=new Comparator<Student>()
    // {
    //     public int compare(Student s1,Student s2)
    //     {
    //         if(s1.age>s2.age)
    //         {
    //             return 1;
    //         }
    //         return -1;
    //     }
    // };

    //Comparator using LAMBDA EXPRESSION:
    // Comparator<Student>comp=(s1,s2)->s1.age>s2.age?1:-1;
    // List<Student>ls=new ArrayList();
    // ls.add(new Student(47,"Dom"));
    // ls.add(new Student(56,"Tom"));
    // ls.add(new Student(67,"Bom"));
    // ls.add(new Student(13,"Rom"));
    // for(Student stud: ls)
    // {
    //     System.out.println(stud);
        //Student [age=47, name=Dom]
        //Student [age=56, name=Tom]
        //Student [age=67, name=Bom]
        //Student [age=13, name=Rom]
    // }
    // Collections.sort(ls);//error(because we have not mentioned the criteria for sorting the Student class,if we sort a list of Integers then it gives no error because the Integer class implements the Comparable interface and that's why by default the sort works for Integers)
    // Collections.sort(ls,comp);
    // System.out.println(ls);//sorts the ls in increasing order of age

    //After implementing the Comparable interface:
    // Collections.sort(ls);//Now,it works for the Student class as well because we have mentioned in the Student class how to compare
    //two Student objects
    // System.out.println(ls);//sorts the Students in increasing order of their age
    //Comparator is a functional interface and so we can use the Lambda Expression as well

//-------------------------------------------STREAM API-------------------------------------------------------
//Introduced in Java 1.8
// List<Integer>ls=Arrays.asList(1,2,3,4,5);
// for(int i=0; i<ls.size(); i++)
// {
//   System.out.println(ls.get(i));
// }
// for(int n: ls)
// {
    // System.out.println(n);
// }
// ls.forEach(n->System.out.println(n));//forEach is a method of the List interface

//Internal Working of the ForEach loop:
//ForEach method takes an object of the Consumer interface which is a Functional interface and has only one method:public void accept()
// Consumer<Integer>con=new Consumer<Integer>() 
//     {
//         public void accept(Integer n)
//         {
//            System.out.println(n);
//         }
//     };

//Use the lambda expression in the above expression:
// Consumer<Integer>con=(n)->System.out.println(n);
// ls.forEach(con);

// int sum=0;
// for(int n:ls)
// {
//     if(n%2==0)
//     {
//         sum=sum+2*n;
//     }
// }
// System.out.println(sum);//12
//There is another way of doing this by Stream API:
//Stream is an interface which belongs to the java.util.Stream package and it has various methods like filter,map,reduce,etc.

//----------------------------------------STREAM API---------------------------------------------
//Stream is an interface which belongs to the java.util.stream package
//nums.stream()returns an object of Stream
//With the stream we can perform many operations and it will not affect the original nums
//We cannot reuse the same Stream again(if we try to use the same Stream again for the 2nd time,it will give the runtime Exception)
// List<Integer>ls=Arrays.asList(1,2,3,4);
// Stream<Integer>s1=ls.stream();
// Stream<Integer>s2=s1.filter(n->n%2==0);
// Stream<Integer>s3=s2.map(n->2*n);
// int result=s3.reduce(0,(c,e)->c+e);
// int result=ls.stream()
            //   .filter(n->n%2==0)//filter takes the Object of a Functional interface called Predicate which has a method named Test which takes an integer Object as the parameter
            //   .map(n->2*n)//Map takes the object of a functional interface called Function which has a method named apply which takes an integer Object as the parameter
            //   .reduce(0,(c,e)->c+e);////0->initial value,c->carry,e->element
// System.out.println(result);//12
// s1.forEach(n->System.out.println(n));//1 2 3 4 
// Stream<Integer>s1=ls.stream()
//                   .filter(n->n%2==0)
//                   .sorted();
// s1.forEach(n->System.out.println(n));//2 4
//If we want to do the filtering with the multiple threads,use parallerStream() instead of Stream().
//but for sorting,we cannot use ParallelStream() because sorting needs all the elements.

//---------------------------------------PARALLEL-STREAM-----------------------------------------------
//ParallelStream works with large amount of data
// int size=10_000;
// List<Integer>ls=new ArrayList<>(size);
// Random ran=new Random();
// for(int i=1; i<=size; i++)
//     {
//         ls.add(ran.nextInt(100));
//     }
// int ans1=ls.stream()
//                     .map(n->2*n)
//                     .reduce(0,(c,e)->c+e);

// long startSeq=System.currentTimeMillis();
// int ans2=ls.stream()
//                     .map(n->2*n)
//                     .mapToInt(n->n)//returns an object of IntStream and IntStream class has a method called sum()
//                     .sum();
// long endSeq=System.currentTimeMillis();
// long startPara=System.currentTimeMillis();
// int ans3=ls.parallelStream()
//           .map(n->2*n)
//           .mapToInt(n->n)
//           .sum();
// long endPara=System.currentTimeMillis();
// System.out.println("Sum1: "+ans1+" Sum2: "+ans2+" Sum3: "+ans3);
// System.out.println("SeqTime: "+(endSeq-startSeq)+" ParaTime: "+(endPara-startPara));
//Whenevee we have simple operations like this,ParallelStream takes more time than simple Stream its because ParallelStream
//is responsible for creating the threads and creating threads take time
//but this is wrong Para takes less time as compared to Seq
// long startSeq=System.currentTimeMillis();
// int ans2=ls.stream()
//                     .map(n->{
//                         try
//                         { 
//                            Thread.sleep(1);
//                         }catch(Exception e)
//                         {

//                         }
//                         return 2*n;
//                     })
//                     .mapToInt(n->n)//returns an object of IntStream and IntStream class has a method called sum()
//                     .sum();
// long endSeq=System.currentTimeMillis();
// long startPara=System.currentTimeMillis();
// int ans3=ls.parallelStream()
//           .map(n->{
//                         try
//                         { 
//                            Thread.sleep(1);
//                         }catch(Exception e)
//                         {

//                         }
//                         return 2*n;
//                     })
//           .mapToInt(n->n)
//           .sum();
// long endPara=System.currentTimeMillis();
// System.out.println("Sum1: "+ans1+" Sum2: "+ans2+" Sum3: "+ans3);
// System.out.println("SeqTime: "+(endSeq-startSeq)+" ParaTime: "+(endPara-startPara));

//------------------------------------OPTIONAL CLASS--------------------------------------
//Introduced in java 1.8
//This class is used to avoid the NullPointerException
// List<String>ls=Arrays.asList("Shreyansh","Shreyanshu","Kapil","Chuttu","Laxmi");
// Stream<String>s1=ls.stream()
//                  .filter(str->str.contains("x"))
//                  .findFirst();//what will happen if we don't have any value,then it will throw the NullPointerException and
//                  //to avoid that we are using the Optional class as shown below:
//1st Way:
// Optional<String>s1=ls.stream()
//                  .filter(str->str.contains("x"))
//                  .findFirst();

// System.out.println(s1.get());//Laxmi
// System.out.println(s1.get());//Exception in thread "main" java.util.NoSuchElementException: No value present
                             //at java.base/java.util.Optional.get(Optional.java:147)
                             //at AdvanceJava.main(AdvanceJava.java:1528)(We are not getting the NullPointerException atleast)
// System.out.println(s1.orElse("NOT FOUND"));//NOT FOUND or Laxmi

//2nd Way:
// String s2=ls.stream()
                //  .filter(str->str.contains("x"))
                //  .findFirst()//returns the Object of the Optional class
                //  .orElse("Not Found");
// System.out.println(s2);//Laxmi or Not Found

//-------------------------------METHOD REFERENCE-----------------------------------------------------------
//Introduced in java 1.8
//Method Reference simply means that we can pass the method name inside the method by specifying this method is responsible 
//to do the work for you
//The only thing is that we have to explicitely mention the Class name or the Object name which does it as shown below:
// List<String>names=Arrays.asList("Shreyansh","Shreyanshu","Naman");
// List<String>uNames=names.stream()
                    //   .map(str->str.toUpperCase())//We are using the str variable only to call the toUppperCase() method
                    //   Now,java says why to do all of that and for that we can also use method reference as below:
                    //   .map(String::toUpperCase)//take every element from the Map and convert it to UpperCase ::->method reference
                    //   .toList();
// System.out.println(uNames);//[SHREYANSH, SHREYANSHU, NAMAN]
// uNames.forEach(System.out::println);//[SHREYANSH, SHREYANSHU, NAMAN]

//--------------------------------CONSTRUCTOR REFERENCE---------------------------------------------------
List<String>names=Arrays.asList("Vishrut","Kapil","Chuutu");
List<Person>ls=new ArrayList<>();
//1st Way:
// for(String name:names)
// {
//     ls.add(new Person(name));
// }

//2nd Way:
ls=names.stream()
         //1st Way:
        // .map(name->new Person(name))
        //2nd Way:
        // .map(Person::new)//[Person [name=Vishrut, age=0], Person [name=Kapil, age=0], Person [name=Chuutu, age=0]]
        // .toList();

// System.out.println(ls);//[Person [name=Vishrut, age=0], Person [name=Kapil, age=0], Person [name=Chuutu, age=0]]
}
}
