package com.shreyansh.config;

import com.shreyansh.Alien;
import com.shreyansh.Computer;
import com.shreyansh.Desktop;
import com.shreyansh.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;

//Java based Configuration:
@Configuration
@ComponentScan("com.shreyansh")
public class AppConfig
{
    //The default name of your bean is actually your method name
    //but we can change it as well as shown below:
    //@Bean(name="comp2")
    //We can also give multiple names to our Bean as follows:
    //@Bean(name={"comp2","beast"})
    //By default,the scope of the bean is singleton that means if we write
    //Desktop dt=context.getBean(Desktop.class);
    //Desktop dt1=context.getBean("comp2",Desktop.class);
    //then both dt and dt1 refer to the same object in the IOC container
    //but what if we want to have two separate objects being created in the IOC container and for that we use @Scope as  follows:
    //@Scope("prototype")
    //using this we will get:
    //Desktop Object created...
    //Desktop Object created...
    //two times because two different objects are created and stored in the IOC container
//    @Bean
//    @Scope("prototype")
//    public Desktop desktop()//The default name of your bean is actually your method name
//    {
//        return new Desktop();//Here we are just writing this code,but this will be exeuted by spring,creating,injecting,managed by spring
//    }

    //Autowiring:
//    @Bean
//    public Alien alien(@Autowired Computer comp)
//    {
//        Alien a=new Alien();
//        a.setAge(25);
//        //a.setComp(desktop());//Here we are doing the tight coupling i.e.everytime Alien's comp field is dependent only on Desktop() object
//        a.setComp(comp);//Now,here Alien Object is dependent on a computer object so it will look at the container and say ,hey container I want a Computer Object ,container will say,I do have a Desktop object which is a computer
//        return a;
//    }

    //but what if we have multiple Computer Objects,then Spring will autowire which Computer Object?
    //and that can be done by using:@Qualifier("name of the bean")->in this qualifier you can mention the name of the object that you want to refer to
    //this is shown below:
//    @Bean
//    public Desktop desktop()
//    {
//        return new Desktop();
//    }
//    @Bean
//    public Laptop laptop()
//    {
//        return new Laptop();
//    }
//
//    @Bean
//    public Alien alien(@Qualifier("desktop") Computer comp)
//    {
//        Alien a=new Alien();
//        a.setAge(25);
//        a.setComp(comp);
//        return a;
//    }
    //there is another way of doing this using @primary as shown below:
//    @Bean
//    public Desktop desktop()
//    {
//        return new Desktop();
//    }
//    @Bean
//    @Primary
//    public Laptop laptop()
//    {
//        return new Laptop();
//    }
//
//    @Bean
//    public Alien alien(Computer comp)
//    {
//        Alien a=new Alien();
//        a.setAge(25);
//        a.setComp(comp);
//        return a;
//    }


}
