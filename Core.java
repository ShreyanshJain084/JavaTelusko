// class Calculator{
//     public int add(int num1,int num2)
//     {
//        int result=num1+num2;
//        return result;
//     }
// }
// class Calc{
//     public void playMusic()
//     {
//        System.out.println("LALALALALAAAAA...");
//     }
//     public String getMeAPen(int cost)
//     {
//         if(cost<5)
//         {
//             return "paise badha";
//         }
//         return "Nice Phone baby";
//     }
// }
// class ABC
// {
    //VALID METHOD OVERLOADING
    // public int add(int num1,int num2)
    // {
    //     return num1+num2;
    // }
    // public int add(int num1,int num2,int num3)
    // {
    //     return num1+num2+num3;
    // }
    // public double add(double num1,int num2)
    // { 
    //    return num1+num2;
    // }

    //INVALID METHOD OVERLOADING
    // public int add(int num1,int num2)
    // {
    //     return num1+num2;
    // }
    // public int add(int num1,int num2,int num3)
    // {
    //     return num1+num2+num3;
    // }
    // public double add(int num1,int num2)//error:Duplicate method add(int, int) in type ABC
    // {
    //     return num1+num2;
    // }
// }
// class School
// {
//     int num=5;//This is called instance variable and it resides in the Heap memory,not in the stack memory
//     public int add(int n1,int n2)
//     {
//         System.out.println(num);
//         return n1+n2;//num1,num2 are called local variables and they reside in the stack memory
//         //of the add method
//     }
// }
// class Student
// {
//    String name;
//    int roll;
//    int marks;
// }
// class Human
// {
//     // String name;
//     // int age;
//     //Make these instance variables private
//     private String name;//Making these instance variables private ensure that these variables can be accessed only inside this class
//     //and these variables cannot be accessed outside of this class
//     private int age;
//     public String getName()
//     {
//         return name;
//     }
//     public int getAge()
//     {
//         return age;
//     }

//     public void setName(String n)
//     {
//         name=n;
//     }
//     public void setAge(int a)
//     {
//         age=a;
//     }

//     public void solve()
//     {
//        System.out.println(name+" "+age);
//     }
// }

// class Human1
// {
//     private String name;
//     private int age;
//     public String getName()
//     {
//         return name;
//     }
//     public int getAge()
//     {
//         return age;
//     }

//     public void setName(String name)
//     {
//         // Human1 obj1=new Human1();
//         // obj1.name=name;//When we assign the values in this way and when we try to get the values then we will get->null 0
//         //So,we can try to pass the object which has called this method and then try to set the value
//         //public void setName(String name,Human1 obj)
//         //obj.name=name;//When we assign the values in this way and when we try to get the values then we will get->Shreyansh 25
//         //But java says why to pass the object when we have this keyword
//         //So,instead of passing the object as a parameter,this keyword is used 
//         //This keyword represents the current object i.e.the object which has called this particular method
//         this.name=name;
//     }
//     public void setAge(int age)
//     {
//         // Human1 obj1=new Human1();
//         // obj1.age=age;//When we assign the values in this way and when we try to get the values then we will get->null 0
//         //So,we can try to pass the object which has called this method and then try to set the value
//         //public void setAge(int age,Human1 obj)
//         //obj.age=age;//When we assign the values in this way and when we try to get the values then we will get->Shreyansh 25
//         //But java says why to pass the object when we have this keyword
//         //So,instead of passing the object as a parameter,this keyword is used 
//         //This keyword represents the current object i.e. the object which has called this particular method
//         this.age=age;
//     }
// }
// class A
// {
//     private String name;
//     private int age;
//     //Constructors are special methods which are used to initialize the instance variables
//     //Constructors are called everytime a new object is created
//     //Constructors must have the same name as that of the class
//     //Constructors do not have any return type 
//     A()
//     {
//         System.out.println("IN CONSTRUCTOR");
//         name="Shreyansh";
//         age=25;
//     }
// }
public class Core {
    public static void main(String[] args){
        // System.out.println("HELLO WORLD");
// -------------VARIABLES-------------------------------------
        // int a=4;
        // int b=6;
        // int result=a+b;
        // System.out.println(result);
//--------------DATA TYPES------------------------------------
        // int num1=9;
		// byte by=127;
		// short sh=558;
		// long l=5854l;
		
		// float f=5.8f;
		// double d=5.8;
		
		// char c='k';
		
		// boolean b=true;
//-------------------LITERALS----------------------------------
        // int num1=0b101;
	    // System.out.println(num1);//5
	
	    // int num2=0x7E;
	    // System.out.println(num2);//126
	
	    // int num3=10_00_00_000;
	    // System.out.println(num3);//100000000
	
	    // float num4=56;
	    // System.out.println(num4);//56.0
	
	    // double num5=56;
	    // System.out.println(num5);//56.0
	
	    // double num6=12e10;
	    // System.out.println(num6);//1.2E11
	
    	// boolean num7= false;
	    // System.out.println(num7);//false
	
    	// char c='a';
	    // System.out.println(c);//a
	
	    // char c1='a';
	    // c1++;
	    // System.out.println(c1);//b

//-----------------TYPE CONVERSION--------------------------------
// double d=5.6;
// int a=d;//error
// int f=5.8;//error
//  int q=6.7f;//error

// byte a=4;
// int q=a;
// System.out.println(a);
// System.out.println(q);

// int a=46;
// byte q=a;//error: incompatible types: possible lossy conversion from int to byte
// // System.out.println(a);
// System.out.println(q);

// int a=46;
// byte q=(byte)a;
// System.out.println(a);
// System.out.println(q);

// int a=258;
// byte q=(byte)a;//258%(256)
// System.out.println(a);//258
// System.out.println(q);//2

// int a=5.6f;//error
// float b=6.7f;
// int q=b;//error
// int q=(int)b;
// System.out.println(q);//6

// TYPE PROMOTION
// byte a=10;
// byte b=30;
// // byte c=a*b;//Type mismatch: cannot convert from int to byte
// int c=a*b;
// System.out.println(c);//300


//-------------------OPERATORS--------------------------------------------
        // int num1=7;
		// int num2=5;
		// int result=num1+num2;
		// System.out.println(result);
        
		// int num1=7;
		// int num2=5;
		// int result=num1-num2;
		// System.out.println(result);

		// int num1=7;
		// int num2=5;
		// int result=num1*num2;
		// System.out.println(result);

		// int num1=7;
		// int num2=5;
		// int result=num1/num2;
		// System.out.println(result);

		// int num1=7;
		// int num2=5;
		// int result=num1%num2;
		// System.out.println(result);

		// int num=7;
//		num=num+2;
//		num+=2;
//		num*=2;
		
		// num++;    //post increment
		// ++num;    //pre increment
		// num--;    //post decrement
		// --num;	  //pre decrement
		// System.out.println(num);
		
        // int num=7;
		// int result=num++;//7 //fetch the value and then increment
        // // int result=++num;//8 //first increment and then fetch the value
		// System.out.println(result);		

//      int x=6;
// 		int y=5;
//		boolean result= x<y;
//		boolean result= x>y;
//		boolean result= x>=y;
//		boolean result= x<=y;
//		boolean result= x!=y;
// 		boolean result= x==y;
// 		System.out.println(result);
// 		double a=8.8;
// 		double b=9.8;
// 		boolean res = a<=b;	//true	
// 		// boolean res = a>=b;//false
	
// 		System.out.println(res);



//------------------SWITCH STATEMENT--------------------------------
// Java's switch statement does not support boolean type. It only supports:

// int, char, byte, short
// String
// enum

    //The following code snippet gives error:
    // boolean n=true;
    // switch(n){
    //     case true://ERROR
    //         System.out.println("HI");
    //         break;
    //     case false:
    //         System.out.println("HI ITS ME");
    //         break;
    // }
    
    // int n=5;
    // switch(n){
    //     case 1:
    //         System.out.println("MONDAY");
    //         break;
    //     case 2:
    //         System.out.println("TUESDAY");
    //         break;
    //     case 3:
    //         System.out.println("WEDNESDAY");
    //         break;
    //     case 4:
    //         System.out.println("THURSDAY");
    //         break;
    //     case 5:
    //         System.out.println("FRIDAY");
    //         break;
    //     case 6:
    //         System.out.println("SATURDAY");
    //         break;
    //     case 7:
    //         System.out.println("SUNDAY");
    //         break;
    //     default:
    //         System.out.println("PLEASE ENTER A VALID WEEKDAY NO");
    // }

//------------------------LOOPS-----------------------------------------
//for->use it when we have fixed number of iterations
//while->when we do not have the fixed number of iterations but when we have the end/termination condition e.g.->reading a file
//do while->when we want to run the code atleast once
//do while loop can be used when suppose we send a message to my friend and at that time the server is not available at the friend's end
//in that case we need the message to be sent atleast once so that we can get the message that server is unable to reach
// int i=5;
// do{
//    System.err.println("HI");
//    i--;
// }while(i>=1);

    // int i=1;
    // for(;i<=5;)
    // {
    //     System.out.println("PUPIL BANNA HAI");
    //     i++;
    // }

    //This code(the below code)will print "PUPIL BANNA HAI" forever and never stop.
    //Why?
    // Step 1: i = 1
    // Step 2: i++ → now i = 2
    // Step 3: for(; i <= 5; ) → no increment expression in the loop!
    // javafor( ; i<=5 ; )
    // Since i is never incremented inside the loop, it stays 2 forever, and 2 <= 5 is always true.

    // int i=1;
    // i++;
    // for(;i<=5;)
    // {// //  ↑        ↑
    // // // no init  no increment ← i never changes!
    //     System.out.println("PUPIL BANNA HAI");
    // }
   
    // Q.Predict the output of the code:
    //     int x=2;
    //     switch(x) {
    //             case 1:
    //             case 2:
    //             case 3:
    //             System.out.println("Fly");
    //             break;
    //             case 4:
    //             System.out.println("Swim");
    //         }
    //         output->fly(no break in case 2)

//------------------------CLASSES AND OBJECTS-----------------------------------------------------
    // int n1=45;
    // int n2=63;
    // Calculator obj=new Calculator();
    // int ans=obj.add(n1,n2);
    // System.out.println(ans);//108

    // Calc obj=new Calc();
    // obj.playMusic();
    // System.out.println(obj.getMeAPen(1));
    // System.out.println(obj.getMeAPen(16));
    // //LALALALALAAAAA...
    // //paise badha
    // //Nice Phone baby

//-------------------------------------METHOD OVERLOADING---------------------------------------
//When we have two or more methods with the same signature but the number of paramters or the type of the paramters with the same number of the parameters differ
//then it is known as method overloading(Documentation of each method wala example diya tha takle ne)
// You cannot overload methods by changing ONLY the return type.
// You can have different return types but the parameter list must also be different.
// Valid Overloading — Different parameters + different return type:
// class Example {

//     int show(int a) {           // ✅ int parameter
//         return a;
//     }

//     double show(double a) {     // ✅ double parameter
//         return a;
//     }

//     String show(String a) {     // ✅ String parameter
//         return a;
//     }
// }
// This is valid because parameters are different.
// Method Overloading Rules->
// ChangeValid Overloading?Different parameter type✅ YesDifferent number of parameters✅ YesDifferent order of parameters✅ YesOnly different return type❌ NoOnly different variable name❌ No
// Key Takeaway
// Java identifies overloaded methods by their method signature
// = method name + parameter list
// Return type is NOT part of the signature.

//--------------------------STACK AND HEAP---------------------------------------
//Every method has its own separate stack 
//Heap can be expanded
// int data=10;
// School sc1=new School();
// School sc2=new School();
// int r1=sc1.add(3,4);
// System.out.println(r1);
// sc1.num=90;
// System.out.println(sc1.num);
// System.out.println(sc2.num);

//--------------------------ARRAY------------------------------------------------
//we store array to store multiple values of the same data type but we can also store them in separate variables
//but suppose we have 100 values then it is not possible to store them in separate separate varibles
//and to document each variable and that is why we use arrays
//Arrays have fixed size that can't be changed once defined
//A variable has limited space in memory and because of that we cannot store multiple values in a single variable
//and that is why we need to define the size of the array initially
// int nums[]={1,2,3,4};//Arrays have contigous memory
// nums[1]=99;
// System.out.println(nums[1]);//99
// int nums[]=new int[5];//{0,0,0,0};
// nums[3]=23;
// System.out.println(nums[3]);//23
//Array reference → always in Stack
// Array data/objects → always in Heap
// new keyword → always allocates memory in Heap
// Heap memory is managed by Garbage Collector

//-----------------------------MULTI-DIMENSIONAL ARRAY------------------------------------
//Math.random() returns a double value

// int arr[][]=new int[3][4];
// for(int i=0; i<3; i++)
// {
//     for(int j=0; j<4; j++)
//     {
//         arr[i][j]=(int)(Math.random()*100);
//     }
// }

// for(int i=0; i<3; i++)
// {
//     for(int j=0; j<4; j++)
//     {
//         System.out.print(arr[i][j]+" ");
//     }
//     System.out.println();
// }

// for(int n[]:arr)
// {
//     for(int m:n)
//     {
//         System.out.print(m+" ");
//     }
//     System.out.println();
// }

//-----------------------JAGGED ARRAY----------------------------------------------
// int nums[][]=new int[3][];
// nums[0]=new int[5];
// nums[1]=new int[3];
// nums[2]=new int[4];
// for(int i=0; i<3; i++)
// {
//     for(int j=0; j<nums[i].length; j++)
//     {
//         nums[i][j]=(int)(Math.random()*100);
//     }
// }
// for(int n[]:nums)
// {
//     for(int m:n)
//     {
//         System.out.print(m+" ");
//     }
//     System.out.println();
// }
//DRAWBACKS OF ARRAY
//Arrays are also objects and that is why they are created and stored inside the heap memory
//Arrays have fixed size
//Arrays have contigous memory inside the heap
//Arrays take time in searching and travelling through it
//Arrays cannot store elements of multiple datatypes

//----------------------ARRAY OF OBJECTS--------------------------------------------------
// int arr[]=new int[5];
// arr[0]=0;
// arr[1]=1;
// arr[2]=2;
// arr[3]=3;
// System.out.println(arr[4]);//0
// for(int i=0; i<arr.length; i++)
// {
//     System.out.print(arr[i]+" ");//0 1 2 3 0 
// }

//  Student s1=new Student();
//  s1.name="Shreyansh";
//  s1.roll=1;
//  s1.marks=10;

//  Student s2=new Student();
//  s2.name="Shreyanshu";
//  s2.roll=2;
//  s2.marks=11;

//  Student s3=new Student();
//  s3.name="Kapil";
//  s3.roll=3;
//  s3.marks=14;

//  System.out.println(s3);//Student@7ad041f3

//Stack->arr=#101
//Heap->101=[#memory address of s1(a1),#memory address of s2(a2),#memory address of s3(a3)]
//Heap->a1=s1 ka dabba,a2=s2 ka dabba,a3=s3 ka dabba

//  Student arr[]=new Student[3];
//  arr[0]=s1;
//  arr[1]=s2;
//  arr[2]=s3;

//  for(int i=0; i<arr.length; i++)
//  {
//     System.out.println(arr[i].name+" "+arr[i].roll+" "+arr[i].marks);
    //Shreyansh 1 10
    //Shreyanshu 2 11
    //Kapil 3 14
//  }

//-------------------ENHANCED FOR LOOP(FOR-EACH LOOP)-------------------------------
// int arr[]=new int[4];
// arr[0]=1;
// arr[1]=2;
// arr[2]=3;
// arr[3]=4;
// for(int val:arr)
// {
//     System.out.println(val);
// }

//  Student s1=new Student();
//  s1.name="Shreyansh";
//  s1.roll=1;
//  s1.marks=10;

//  Student s2=new Student();
//  s2.name="Shreyanshu";
//  s2.roll=2;
//  s2.marks=11;

//  Student s3=new Student();
//  s3.name="Kapil";
//  s3.roll=3;
//  s3.marks=14;

//  Student arr[]=new Student[3];
//  arr[0]=s1;
//  arr[1]=s2;
//  arr[2]=s3;

//  for(Student stud:arr)
//  {
//     System.out.println(stud.name+" "+stud.roll+" "+stud.marks);
//  }

//---------------------STRING----------------------------------------------------
//String is a class 

// String name;
// System.out.println(name);//error: variable a might not have been initialized(This is a Local Variable — and local variables in Java have NO default value!)
// int a;
// System.out.println(a);//error: variable a might not have been initialized(This is a Local Variable — and local variables in Java have NO default value!)

// 🔍 The Difference
// java// ❌ LOCAL VARIABLE — no default value
// void myMethod() {
//     String name;                    // declared but NOT initialized
//     System.out.println(name);       // ❌ ERROR!
// }
// java// ✅ INSTANCE VARIABLE — has default value (null)
// class Example {
//     String name;                    // instance variable → default = null

//     void myMethod() {
//         System.out.println(name);   // ✅ prints: null
//     }
// }

// 📌 Key Rule
// Variable Type -> Instance variable      Static variable          Local variable
// Default Value -> ✅ Has default(null)  ✅ Has default (null)    ❌ NO default
// Example       -> Declared inside class  Declared with static     Declared inside method
   
//  String name=new String();
//  System.out.println(name);//prints nothing

// String name=new String("NAVIN");
// // System.out.println(name);//NAVIN
// // System.out.println(name.hashCode());//74056040
// System.out.println(name.concat("Shreyansh"));//NAVINShreyansh
// System.out.println(name.charAt(1));//A

//When we write String a="s";//then an object is created in the heap 

//----------------------MUTABLE AND IMMUTABLE STRING---------------------------------
//String are immutable
//There is a special memory space in the heap which is known as String constant pool(SCP)(Immutable Strings are stored here)
//Whenever we create a string, then first Java finds whether this string is present in the String constant pool or not
//Suppose this string is not present in the SCP ,then the java creates a new String object and place it in the SCP and returns the reference of it
//Suppose this string is already present in the SCP ,then the java does not create a new String object and returns the reference of the old already created String object in the SCP.

// String name="Shreyansh";
// name=name+"Jain";//here we are 
// System.out.println("Hello "+name);//Hello ShreyanshJain

// String s1="Shreyanshu";
// String s2="Shreyanshu";
// System.out.println(s1==s2);//true
//Memory->
// Stack->s2=103 
//        s1=103
//        name=105
// Heap-> 101=Shreyansh
//        103=Shreyanshu
//        105=ShreyanshJain

//--------------------------STRINGBUFFER AND STRINGBUILDER-----------------------------------------------
//StringBuffer provides you mutable strings
//To make it more efficient,StringBuffer gives you a buffersize(capacity) of 16 bytes so that suppose there is not enough 
//contigous memory space in the heap,then there is no problem as there is 16 extra 16 bytes so that contigous memory can be allocated
// StringBuffer sb=new StringBuffer();
// System.out.println(sb.capacity());//16
// StringBuffer sb1=new StringBuffer("Shreyansh");
// System.out.println(sb1.capacity());//25
// System.out.println(sb1.length());//9
// System.out.println(sb1.append("Jain"));//ShreyanshJain
//String str=sb1;//Type mismatch: cannot convert from StringBuffer to String
// String str=sb1.toString();
// System.out.println(str);//Shreyansh
// sb1.deleteCharAt(4);//Shreansh
// sb1.insert(0,"PAPA");//PAPAShreansh
//sb1,.setLength(30);//sets the length of the string to be 30 and all the other characters after the string original length will be empty
// sb1.ensureCapacity(100);//sets the minimum capacity
//StringBuffer is Thread safe and StringBuilder is not
// System.out.println(sb1);

//-----------------------ENCAPSULATION-------------------------------------------------------
// Human h1=new Human();
// System.out.println(h1.name+" "+h1.age);//null 0
// h1.solve();//null 0
// h1.name="Shreyansh";
// h1.age=25;
// System.out.println(h1.name+" "+h1.age);//Shreyansh 25

//Since we have made the instance variables as private,we cannot access them here
//So, how do we access them,we can access them by asking them through the methods which are known as getters and setters
// h1.setAge(25);
// h1.setName("Shreyansh");
// System.out.println(h1.getName()+" "+h1.getAge());//Shreyansh 25
//We are basically binding our data with the methods and the only way to access that data is through methods
//so that no-one from the outside world can access that directly and that is known as ENCAPSULATION

//----------------------------------THIS KEYWORD-----------------------------------------------------------
        // Human1 obj=new Human1();
        // // obj.setAge(25,obj);//Shreyansh 25
        // // obj.setName("Shreyansh",obj);//Shreyansh 25
        // System.out.println(obj.getName()+" "+obj.getAge());//Shreyansh 25

//---------------------------------CONSTRUCTOR-------------------------------------------------------------
// Human1 obj1=new Human1();
// System.out.println(obj1.getName()+" "+obj1.getAge());//null 0

// A obj=new A();//IN CONSTRUCTOR
    }
}
