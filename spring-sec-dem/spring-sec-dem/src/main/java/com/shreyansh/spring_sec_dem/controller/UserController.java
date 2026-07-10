package com.shreyansh.spring_sec_dem.controller;

import com.shreyansh.spring_sec_dem.model.User;
import com.shreyansh.spring_sec_dem.service.JwtService;
import com.shreyansh.spring_sec_dem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    private UserService service;

    @Autowired
    AuthenticationManager authenticationManager;

    @PostMapping("register")
    public User register(@RequestBody User user)
    {
        return service.saveUser(user);
    }


//    @PostMapping("login")
//    public String login(@RequestBody User user)
//    {
//        //Now in build in spring security,we have something called user password authentication token.
//        //So every time it checks it,it'll verify your username password, it'll generate a token.
//        //And with that we can actually check if the user is valid or not.
//        //And what it returns is the authentication object.
//        //See, ultimately the username password is verified with the help of authentication.
//        //This is the object which holds the data,and once you get, I mean you have to put the data of user into this.
//        //And the way you can do that is through authentication manager.
//        //See, ultimately when you send a request,a request goes to the authentication manager. From that it goes, it uses something called authentication provider.
//        //In our case, we are using a Dao authentication provider.
//        //And this uses object of authentication, right?
//        //So if you want to get this hold of this object,we have to use object of authentication manager, but we don't have it.
//        //So I want one of the bean for authentication managers.(SEE SpringSecurity.java file)
//        Authentication authentication = authenticationManager
//                .authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
//
//        if(authentication.isAuthenticated())
//            return "Success";
//        else
//            return "Login Failed";
//
//    }

    //Now,we will generate a token:
    @Autowired
    private JwtService jwtService;
    @PostMapping("login")
    public String login(@RequestBody User user)
    {
        //Now in build in spring security,we have something called user password authentication token.
        //So every time it checks it,it'll verify your username password, it'll generate a token.
        //And with that we can actually check if the user is valid or not.
        //And what it returns is the authentication object.
        //See, ultimately the username password is verified with the help of authentication.
        //This is the object which holds the data,and once you get, I mean you have to put the data of user into this.
        //And the way you can do that is through authentication manager.
        //See, ultimately when you send a request,a request goes to the authentication manager. From that it goes, it uses something called authentication provider.
        //In our case, we are using a Dao authentication provider.
        //And this uses object of authentication, right?
        //So if you want to get this hold of this object,we have to use object of authentication manager, but we don't have it.
        //So I want one of the bean for authentication managers.(SEE SpringSecurity.java file)
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));

        if(authentication.isAuthenticated())
            return jwtService.generateToken(user.getUsername());
        else
            return "Login Failed";

    }
    //SEE THE JwtService.java file
}

