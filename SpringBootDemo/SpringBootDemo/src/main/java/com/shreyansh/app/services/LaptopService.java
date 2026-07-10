package com.shreyansh.app.services;

import com.shreyansh.app.models.Laptop;
import com.shreyansh.app.repository.LaptopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LaptopService
{
    @Autowired
    private LaptopRepository repo;
    public void addLaptop(Laptop lap)
    {
        repo.save(lap);
        System.out.println("method called");
    }
    public boolean isGoodForProgramming()
    {
        return true;
    }
}
