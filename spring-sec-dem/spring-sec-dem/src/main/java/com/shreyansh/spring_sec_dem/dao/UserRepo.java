package com.shreyansh.spring_sec_dem.dao;

import com.shreyansh.spring_sec_dem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer>
{
    User findByUsername(String username);
}
