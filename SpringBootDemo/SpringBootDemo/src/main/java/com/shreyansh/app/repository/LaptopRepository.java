package com.shreyansh.app.repository;

import com.shreyansh.app.models.Laptop;
import org.springframework.stereotype.Repository;

@Repository
public class LaptopRepository
{
    public void save(Laptop lap)
    {
        System.out.println("saved in DB...");
    }
}
