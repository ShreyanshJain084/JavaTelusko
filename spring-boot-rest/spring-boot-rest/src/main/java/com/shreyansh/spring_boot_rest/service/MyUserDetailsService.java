package com.shreyansh.spring_boot_rest.service;

import com.shreyansh.spring_boot_rest.repo.UserRepo;
import com.shreyansh.spring_boot_rest.models.UserPrincipal;
import com.shreyansh.spring_boot_rest.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService
{
    @Autowired
    private UserRepo repo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
    {
        User user=repo.findByUsername(username);
        if(user==null)
        {
            System.out.println("User 404");
            throw new UsernameNotFoundException("User 404");
        }
        return new UserPrincipal(user);
    }
}
