package com.shreyansh;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//it is a stereotype Annotation in spring which helps your spring framework to understand that this Alien class where spring has to create and manage the objects for it
@Primary
public class Laptop implements Computer
{
    @Override
    public void compile()
    {
        System.out.println("Compiling using the Laptop...");
    }
}
