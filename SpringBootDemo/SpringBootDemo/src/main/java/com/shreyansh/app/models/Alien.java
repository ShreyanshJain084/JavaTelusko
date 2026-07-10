package com.shreyansh.app.models;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Alien
{
//    @Autowired
//    Laptop lap;
//    public void code()
//    {
//        lap.compile();
//        System.out.println("coding...");
//    }


    @Value("25")
    private int age;
    private Computer comp;

    public int getAge()
    {
        return age;
    }


    public void setAge(int age) {
        this.age = age;
    }

    public Computer getComp() {
        return comp;
    }

    @Autowired
    @Qualifier("desktop")
    public void setComp(Computer comp) {
        this.comp = comp;
    }


    public void code()
    {
        comp.compile();
    }
}
