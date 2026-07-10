package com.shreyansh.spring_boot_rest.repo;

import com.shreyansh.spring_boot_rest.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer>
{
    User findByUsername(String username);
}
