// class Student
// {
//     String name;
//     int marks;
//     Student()//default constructor
//     {
//        name="papa";
//        marks=16;
//     }
//     Student(String name,int marks)//parametrized constructor
//     {
//         this.name=name;
//         this.marks=marks;
//     }
// }

// class Mobile
// {
//     // String brand;
//     // int price;
//     // String name;
//     //What if we want to have a variable which is common to all the objects or we can say that is common to the class
//     //that is why we use the static keyword
//     String brand;
//     int price;
//     static String name;
//     //Static variables can be accessed inside a non-static method as shown below:
//     public void show()
//     {
//         System.out.println(this.brand+" "+this.price+" "+this.name);//here
//     }
// }

// class Student
// {
//     String name;
//     int age;
//     static int marks;
//     //Whenever a new object is created,two things happen:
//     //first->class loads
//     //Whenever a class is loaded,the static block gets executed 
//     //and one class is loaded only once and that means that static block also gets executed only once and first
//     //no matter how many objects of that class are created.
//     //A class is loaded only when atleast one object of that particular class is created
//     //and if we want to load a class w/o even creating an object of that class,then use:Class.forName("Student");->this line will not create the object ,it just loads the class(this throws an exception that is classnotfoundexception)
//     //here forName()is a static method
//     //second->object is created and whenver an object is created,the constructor gets called everytime
//     static//this static block is called only once
//     {
//         marks=7;
//     }
//     Student()
//     {
//         name="shreyansh";
//         age=25;
//         // marks=7;//this marks is a static varable and it is initialized everytime a new object is created
//         //but why do we do that
//         //and that is why we have the static block which is used to initialize the static instance variables.
//     }
// }

// class ABC
// {
//     int a;
//     String b;
//     public ABC()
//     {
//         System.out.println("OBJECT CREATED");
//     }
//     public void show()
//     {
//         System.out.println("HI");
//     }
// }

// class Calc
// {
//    public int add(int num1,int num2)
//    {
//     return num1+num2;
//    }
//    public int sub(int num1,int num2)
//    {
//     return num1-num2;
//    }
// }
// class AdvCalc extends Calc
// {
//     //for inheritance,you need a class file and not a java file
//    public int mul(int num1,int num2)
//    {
//     return num1*num2;
//    }
//    public int div(int num1,int num2)
//    {
//     return num1/num2;
//    }
// }

// class A
// {
//   public A()
//   {
//     System.out.println("In A default");
//   }
//   public A(int num)
//   {
//     System.out.println("In A int");
//   }
// }
// class B extends A
// {
//    public B()
//    {
//     System.out.println("In B Default");
//    }
//    public B(int num)
//    {
//     this();
//     System.out.println("In B int");
//    }
// }

// class One
// {
//     public void show()
//     {
//         System.out.println("In One show");
//     }
//     public void config()
//     {
//         System.out.println("In One config");
//     }
// }
// class Two extends One
// {
//     //after overriding:
//     public void show()
//     {
//         System.out.println("In Two show");
//     }
// }

// class Calc1
// {
//     public int add(int num1,int num2)
//     {
//         return num1+num2;
//     }
// }
// class AdvCalc1 extends Calc1
// {
//     public int add(int num1,int num2)
//     {
//         return num1+num2+1;
//     }
// }

// class Alpha
// {
//  public void show()
//  {
//     System.out.println("In Alpha show");
//  }   
// }
// class Beta extends Alpha
// {
//     public void show()
//     {
//      System.out.println("In Beta show");
//     } 
// }
// class D
// {

// }
// class Cog
// {
//     String project;
//     int eid;
//     public String toString()
//     {
//         return "Hey";
//     }
//     public boolean equals(Cog that)
//     {
//         return this.project.equals(that.project) && this.eid==that.eid;
//     }
// }
// class Papa
// {
//     public void show1()
//     {
//         System.out.println("In Papa show");
//     }
// }
// class Son extends Papa
// {
//     public void show2()
//     {
//         System.out.println("In Son show");
//     }
// }
public class CoreTwo{
    public static void main(String[] args)//here also we use the main method as static
    //if we do not have the main method as static that means main becomes the non-static method and we have to create an object of HelloTwo to call
    //the main method but we know that main method is the starting point of the Exectuion of the program
    //and if the execution itself is not started than how can you create the object of HelloTwo and there will be a 
    //deadlock condition and that is why we use the static keyword
    {
        // School.show();//error//we cannot call a non-static method with the class
//------------------------DEFAULT AND PARAMETRIZED CONSTRCUTOR----------------------------------
    //    Student s1=new Student();
    //    Student s2=new Student("Shreyansh",25);
    //    System.out.println(s1.name+" "+s1.marks);//papa 16
    //    System.out.println(s2.name+" "+s2.marks);//Shreyansh 25

//------------------------STATIC VARIABLES------------------------------------------------------
// Mobile m1=new Mobile();
// m1.brand="Apple";
// m1.price=15000;
// m1.name="SmartPhone";

// Mobile m2=new Mobile();
// m2.brand="Samsung";
// m2.price=150;
// m2.name="SmartPhone";

// m1.show();//Apple 15000 SmartPhone
// m2.show();//Samsung 150 SmartPhone

//after creating the static variable:
// Mobile m1=new Mobile();
// m1.brand="Apple";
// m1.price=15000;
// m1.name="SmartPhone";

// Mobile m2=new Mobile();
// m2.brand="Samsung";
// m2.price=150;
// m2.name="SmartPhone";
// // Mobile.name="Phone";//Static variables can be accessed via the class name as well as the object itself
// m1.name="asdasd";
// m1.show();//Apple 15000 asdasd
// m2.show();//Samsung 150 asdasd
// //We have changed the name of the m1 object but the name of the m2 object also is changed because name is a static variable and 
// //is shared between all the objects and that is why if we change it for any one object then it gets changed for every other object 
// //as well

//---------------------------------------STATIC METHODS-----------------------------------------------------

// class School
// {
//    String name;
//    int age;
//    public void show()//this is a non static method or an instance method and to call this
//    //method we need to have an object of School class and only then you can call this method
//    {
//     System.out.println(this.name+this.age);
//    }
// //    public static void show1()//This is a static method and this method directly can be called with the help of the class
// //    but it cannot have the non static variables inside it as shown below:
// //    {
// //     System.out.println(this.name+this.age);//error
// //    }
//    //but we can pass the object reference:
//    public static void show1(School obj)
//    {
//     System.out.println(obj.name+obj.age);
//    }
   
// }

//------------------------------------------STATIC BLOCK------------------------------------------
//SEE ABOVE
//-----------------------------------------NAMING CONVENTIONS-------------------------------------
// Camel casing

// class and interface - Calc       ( first letter capital)
//variable and method - marks, show()    (small letters)
// constants - PIE, BRAND       (all capital letters)


//showMyMarks()     (first letter of each word is capital from second word)
//show_my_marks()   (words join by underscore)

// MyData
//MY_DATA->constant
// age, DATA, Human()

//-----------------------------------------ANONYMOUS OBJECT-------------------------------------
// reference created here<---ABC obj=new ABC();-->object created here
        //new ABC()-->Anonymous object i.e. object without the reference variable and the anonymous object can't be reused
        //new ABC().show();->a new object is created
        // new ABC().show();->a new object is created

//-----------------------------------------INHERITANCE------------------------------------------
//Inheritance means using the features of the super class
//When we have two classes out of which one inherits the properties of the other class,then the class whose properties
//are inherited is k/a parent/base/super class and the class which inherits the properties is k/a child/derived/sub class
//is a relationship exists here(foruner is a class,laptop is a computer).
//this concept exists because we want to have separate functionalities of both the classes(e.g.->Calc and AdvanceCalc) and 
//we do not have to write the code
//again and agian

//Suppose we have two class: A and B in the same java file named A.java and now when we compile A.java using javac A.java,
//then two .class files wil be created: A.class and B.class
//Now,suppose class B is in another file named B.java and now if we compile the A.java using javac A.java,then only A.class
//file will be created and the B.class file will not be created
// Now,suppose class B is in another file named B.java and A.java file contains:
//B obj=new B();
// now if we compile the A.java using javac A.java,then both A.class file and B.class will be created 

// AdvCalc obj=new AdvCalc();
// int r1=obj.add(3,4);
// int r2=obj.sub(3,4);
// int r3=obj.mul(3,4);
// int r4=obj.div(33,4);
// System.out.println(r1+" "+r2+" "+r3+" "+r4);//7 -1 12 8

//-------------------------------MULTILEVEL INHERITANCE------------------------------------------------
//SEE THE SCREENSHOT
//We use the concept of Inheritance to remove the code redundancy

//-------------------------------MULTIPLE INHERITANCE--------------------------------------------------
//Java does not support multiple inheritance i.e.->DIAMOND PROBLEM
//SEE THE SCREENSHOT

//--------------------------------THIS AND SUPER METHODS-----------------------------------------------
//this() method is used to execute the constructor of the same class
//super() method is used to execute the constructor of the super class
//Every constructor has a default super() method

// B obj=new B();//In B Default
        // B obj1=new B(5);//In B int
        //B obj=new B();//In A default
                      //In B Default
        //B obj=new B(4);//In A default
                            //In B Default
                            //In B int

//---------------------------METHOD OVERRIDING-------------------------------------------------------
//Here we created two classes->One(parent class) and Two(child class)
        //child class does not have any method but the parent class have two methods named->show() and config()
        //we can call the show() and the config() methods of the parent class from the object of the child class as shown below:
        // Two obj=new Two();
        // obj.show();//In One show
        // obj.config();//In One config

        //Now,I want that when I call the show() method then another definition runs
        //this can be done in two ways->
        //1)write the definitions of both the functions in the child class
        //2)override the show method

        //obj.show();//In Two show
        //obj.config();//In One config

        // AdvCalc1 obj=new AdvCalc1();
        // int r=obj.add(3, 4);
        // System.out.println(r);//8

//Method Overriding in Java
//📌 Direct Answer

//When a child class provides its own implementation of a method that is already defined in the parent class — this is called Method Overriding.


//🔍 Simple Example
//class Animal {
//     void sound() {
//         System.out.println("Animal makes a sound");  
//     }
// }

// class Dog extends Animal {
//     @Override
//     void sound() {                                    
//         System.out.println("Dog Barks");  // ✅ overrides parent method
//     }
// }

// class Main {
//     public static void main(String[] args) {
//         Animal obj = new Dog();
//         obj.sound();   // Output: Dog Barks
//     }
// }
// Output:
// Dog Barks

// 📌 Overriding vs Overloading
// Feature                Overriding            Overloading
// Where                  Parent & Child class  Same class
// Parameters             Must be same          Must be different
// Return type            Must be same          Can be different
// Polymorphism           Runtime               Compile time
// Override               ✅ Used              ❌ Not used
// Access modifier        must be same or wider

// 📌 Rules of Method Overriding
// javaclass Parent {
//     void show(int a) {         // ✅ same method name
//         System.out.println(a); // ✅ same parameter
//     }                          // ✅ same return type
// }


// class Child extends Parent {
//     @Override
//     void show(int a) {         // ✅ follows all rules
//         System.out.println("Child: " + a);
//     }
// }
// RuleDetailMethod nameMust be sameParametersMust be sameReturn typeMust be sameAccess modifierMust be same or widerstatic method❌ Cannot be overriddenfinal method❌ Cannot be overriddenprivate method❌ Cannot be overridden

// 🔍 super keyword — Call Parent Method
// javaclass Dog extends Animal {
//     @Override
//     void sound() {
//         super.sound();  // calls Animal's sound()
//         System.out.println("Dog Barks");
//     }
// }
// Output:
// Animal makes a sound
// Dog Barks

// 💡 Key Takeaway

// Method Overriding is used to achieve Runtime Polymorphism
// — the correct method is decided at runtime based on the object type, not reference type!

//------------------------------------PACKAGES----------------------------------------------
//Package is just like a folder which contains files and a package can be contained inside the another package as well
//Every class extends the Object class
//Suppose we have two classes name Calc and AdvCalc and since these two classes are interrelated,we can put them in a package
//suppose named tools
//so we can write package tools; inside both of these classes on the top
//And now suppose there is another class named demo and in that class we want to use the Calc and AdvCalc classes and for that
//we have to write import tools.Calc and tools.AdvCalc inside the Demo class
//java.lang.* is writtem implicitely in each file and because of that only we can use classes such as String,System w/o importing
//any package
//Now suppose we have one package and inside that package we have another package and a separate class
//and now when we do import outerpackage.*->it will import all the files inside the outer package and not all the folders inside
//the outerpackage
//and for that we have to write:outerpackage.innerpackage.*->to use all the files inside the innerpackage

//------------------------------------ACCESS MODIFIERS----------------------------------------------
//We cannot have two public classes in the same file
//SEE THE SCREENSHOT

//------------------------------------POLYMORPHISM--------------------------------------------------
//Same object or the same reference will have different behaviour based on how you created the instance of it
//Compile time polymorphism(Achieved by Method overloading)->The behaviour is defined at compile time(When you compile the file and at that time we know what thing will get executed)
//Runtime polymorphism(Achieved by Method overriding)->The behaviour is defined at runtime(Which method will be executed is decided at runtime is known as runtime)

//------------------------------------DYNAMIC METHOD DISPATCH---------------------------------------
//Runtime Polymorphism is implemented through Dynamic method dispatch
// Alpha obj=new Alpha();
        // obj.show();//In Alpha show
        // Beta obj2=new Beta();
        // obj2.show();//In Alpha show
        // Alpha obj3=new Beta();
        // obj3.show();//In Alpha show
        // Alpha obj4=new Beta();
        // obj4.show();//In Beta show
        //Same obj is behaving differently in different conditions and that is polymorphism
        //but that happens only with child and parent classes
        //Alpha obj5=new D();
        //obj5.show();//this will not work as class D does not extend class A

//------------------------------------FINAL------------------------------------------------------------
//final keyword->used with variables(to make the variables constant and cannot be reassigned),methods(to stop a method from being overridden),classes(to stop the inheritance of the class so that class cannot be extended)

//---------------------------------EQUALS AND HASHCODE-------------------------------------------------
        // Cog obj=new Cog();
        // obj.project="Discover";
        // obj.eid=2442570;
        //before overriding toString(): 
        //System.out.println(obj);//Cog@7ad041f3(When you call System.out.println(obj), it internally calls obj.toString())
        //System.out.println(obj.toString());//Cog@7ad041f3(.getClass().getName()+"@"+.Integer.toHexString(hashCode());
        //after overriding toString():
        // System.out.println(obj);//Hey
        // System.out.println(obj.toString());//Hey

        // Cog obj1=new Cog();
        // obj1.project="Discover";
        // obj1.eid=2442570;
 
        // Cog obj2=new Cog();
        // obj2.project="Discover";
        // obj2.eid=2442570;

        //Theory of equals() and ==:
        //== with Objects in Java:
        //== compares references (memory addresses), not the actual content of objects.
        // It checks: "Are both variables pointing to the same object in memory?"
        // String a = new String("hello");
        // String b = new String("hello");
        // String c = a;
        // System.out.println(a == b);  // false ❌ — different objects in heap
        // System.out.println(a == c);  // true  ✅ — same reference
        //Even though a and b have the same content, they are two separate objects in the heap, so == returns false.
        //.equals()->.equals() compares content ONLY if the class overrides it.
        //Otherwise it behaves exactly like ==.
        //Classes like String, Integer, Double etc. come with equals() already overridden by Java, which is why we're used to 
        //thinking "equals compares content" — but that's not always the case.
        //Special Case — String Pool
        // String a = "hello";   // goes to String pool
        // String b = "hello";   // reuses same pool object
        // System.out.println(a == b);  // true ✅ — same pooled reference
        //String literals are cached in the String pool, so == can return true — but don't rely on this. Always use .equals() for string comparison.
        //Rule of Thumb
        //Use == for primitives (int, char, etc.)
        //Use .equals() for objects — unless you explicitly want to check if two variables point to the exact same instance

        // boolean result1=obj1==obj2;
        // System.out.println(result1);//false
        //boolean result2=obj1.equals(obj2);
        //System.out.println(result2);//false(because we have not overridden the deafult equals() and that is why the default equals() is used which compares only the memory addresses and not the content and that is why false)
        
        //After overridng equlas():
        // boolean result2=obj1.equals(obj2);
        // System.out.println(result2);//true

        //Two objects are said to be equal when they have the SAME hashCode AND .equals() returns true.
        //StringBuffer and StringBuilder does not override equals and
        //hashcode methods.
        //The equals and hashcode contract says:
        //If two objects are equals according to equals() method, then
        //their hashcode must be same but reverse is not true i.e. if two
        //objects have same hashcode then they may/may not be equals.

//----------------------------------UPCASTING AND DOWNCASTING--------------------------------------------------
// double a=6.7;
        // int b=a;//error:Type mismatch: cannot convert from double to int
        // double a=6.8;
        // int c=(int)a;//TYPECASTING
        // System.out.println(c);//6

        // Papa p=new Papa();
        // p.show1();//In Papa show
        // p.show2();//error:The method show2() is undefined for the type Papa

        // Papa p=new Son();
        // p.show1();//In Papa show
        // p.show2();//error:The method show2() is undefined for the type Papa

        // The above code and the below code are both Exactly the Same!
        // Papa p = new Son(); is implicitly upcasting — Java does it automatically.
        // Papa p = (Papa) new Son(); is explicitly upcasting — you're just writing it out manually.(Treat this Son object as a Papa type)
        //Reference type (Papa) decides what methods are accessible at compile time.

        // Papa p=(Papa)new Son();//This is k/a UPCASTING
        // p.show1();//In Papa show
        // p.show2();//error:The method show2() is undefined for the type Papa(We cannot call show2 because the reference variable is of type PAPA and the reference variable has no idea what is this show2())
        //Even the below code also does not work:
        // Son s=p;//error:Type mismatch: cannot convert from Papa to Son
        //To Access show2(), You Need Explicit Downcasting:
        //Son s = (Son) p;  // explicit downcasting(I know this is reference of Papa but the object is of Son,so whenever you assign,I want the tpye to be of Papa and we are downcasting it to child reference)
        //s.show2();        // ✅ Now accessible
        
//----------------------------------------WRAPPER CLASSES--------------------------------------------------------
////Java is not purely object oriented i.e. primitive types do not extend the Object class
        //but some frameworks(Collections) work with only objects
        //and that is why Wrapper classes are there:
        //For every primitive type,we have a class for it and these classes are k/ Wrapper classes and these Wrapper classes extend the Object class
        // int num=7;
        // Integer a=new Integer(num);//This is k/a boxing
        // Integer a=num; //This is k/a autoboxing(When we assigning a primitive value to an object type)
        // int num2=a.intValue();//This is k/a unboxing
        // int num2=a;//this is k/a auto-unboxing(When we are fetching a primitive value from an object type)
        // String str="22";
        // int b=Integer.parseInt(str);
        // System.out.println(b*8);
}
}