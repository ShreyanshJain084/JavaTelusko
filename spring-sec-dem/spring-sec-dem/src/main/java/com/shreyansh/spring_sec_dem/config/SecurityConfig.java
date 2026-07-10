package com.shreyansh.spring_sec_dem.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig
{
//    //If we want to change the configuration,we have to return the object of Security Filter Chain
//    //and that means we have to create a bean which will return the Object of Security Filter Chain and that is how we are changing the config
//    //By the below method,we are just disabling the default configuration of the Spring Security
////    @Bean
////    public SecurityFilterChain securityFilterChain(HttpSecurity http)
////    {
////        //We are doing nothing here and hence Spring will allow to access every page without Authentication and Authorization
////        return http.build();
////    }
//    //Now,we will configure the Security in our own way:
//    //There are two ways to do that :
//    //1)with lambda:
//    //In Stateless,we do not have to send the token with the post/delete/put requests.
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
//    {
//
//        http.csrf(customizer->customizer.disable());
//        http.authorizeHttpRequests(request->request.anyRequest().authenticated());
//        http.httpBasic(Customizer.withDefaults());
//        http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
//
//        //2nd Way(Without Lambda):
//        /*
//         * Customizer<CsrfConfigurer<HttpSecurity>> custCsrf = new
//         * Customizer<CsrfConfigurer<HttpSecurity>>() {
//         *
//         * @Override public void customize(CsrfConfigurer<HttpSecurity> configurer) {
//         *
//         * configurer.disable(); } };
//         *
//         * Customizer<AuthorizeHttpRequestsConfigurer<HttpSecurity>.
//         * AuthorizationManagerRequestMatcherRegistry> custHttp = new
//         * Customizer<AuthorizeHttpRequestsConfigurer<HttpSecurity>.
//         * AuthorizationManagerRequestMatcherRegistry>() {
//         *
//         * @Override public void customize(
//         * AuthorizeHttpRequestsConfigurer<HttpSecurity>.
//         * AuthorizationManagerRequestMatcherRegistry registry) {
//         * registry.anyRequest().authenticated();
//         *
//         * } };
//         *
//         * http.authorizeHttpRequests(custHttp); http.csrf(custCsrf);
//         */
//        return http.build();
//    }
//
//    //So far,we have been working with only one user and for that too we have fixed,hardcoded usernma eand the password in the application.properties file
//    //But what if we have multiple users?
//    //The way you can achieve that, if you go back to your security configuration,and if you don't mention anything here by default,the spring security uses something called a UserDetailsService.Now it uses this class to basically check for your application properties and see do you have username password there
//    //If yes, it will use it, but we don't want to use that. We want to define our own UserDetailsService. So what we will do is let's create a bean which will return a UserDetailsService object:
////    @Bean
////    public UserDetailsService userDetailsService() {
////
////        UserDetails user= User
////                .withDefaultPasswordEncoder()//here we are saying that we are not going to use any other Password Encoder as of now and go with the default one
////                .username("navin")
////                .password("n@123")
////                .roles("USER")
////                .build();
////
////        UserDetails  admin=User
////                .withDefaultPasswordEncoder()//here we are saying that we are not going to use any other Password Encoder as of now and go with the default one
////                .username("admin")
////                .password("admin@789")
////                .roles("ADMIN")
////                .build();
////
////        return new InMemoryUserDetailsManager(user,admin);
////    }
//    //Now what will happen is your spring security will look at this particular object to get the data for the user.
//    //So whatever data you're going to return on this will be your actual data where a spring security will check.
//    //There is an inbuilt class which we can use.
//    //So I can simply say return.
//    //And the name of the inbuilt class is, if you can see,
//    //we have something called InMemoryUserDetailsManager.
//    //So we are going to use this because this particular object,
//    //and if you see this implements, user details manager,
//    //which extends user detail service.
//    //So indirectly, this particular class,
//    //which is InMemoryUserDetailsManager
//    //implements the user detail service.
//
//    //Now,here also we are hardcoding the user details
//    //How do we get the user details from the database?
//    //And for that we have created a table:Users in the Postgresql and we have also inserted data in that table and we have also defined connection properties in the application.properties and we have also added the spring data jpa and the Postgresql dependency in the pom.xml file
//    //Now,we will write code to get the userdetails from the database
//    //Spring provides us security
//    //There are different types/ways of getting Authentication and to provide those Authentications,we have Authentication Providers
//    //SEE THE SCREENSHOTS(Authentication Provider wala aur uske agla wala)
//    //Whenever we are working with the Spring Security,it will provide a default Authentication Provider
//    //But we want to create our own Authentication Provider which we will link with the database
//
//    @Autowired
//    private UserDetailsService userDetailsService;
//
//
//    @Bean
//    public AuthenticationProvider authProvider() {
//        //Now for different type of authentication,we have different type of authentication provider.
//        //Now since we are working with database,we have something called a DAO authentication provider.
//        //Now, this basically connects with the database
//        //and it'll return the object.
//        //but then this will not work
//        //because this particular class object has no idea
//        //which DBMS you're working with.
//        //How do I represent a user class?
//        //And what is the user table name?
//        //So we have to mention all those things.
//        //And the way you can do that is we have
//        //to create a user detail service.
//        //We do have it here,
//        //but then this user detail service
//        //works with the static values.
//        //We don't want to work with static values.
//        //I don't want to work with static values now.
//        //I want to have a dynamic database connectivity.
//        //Authentication provider will say, I will check,
//        //but tell me how do I connect with the user table?
//        //What's the process I have follow?
//        //And that is taken care by the user detailed service.
//        //Now,we will implement this UserDetailsService.class file
//        DaoAuthenticationProvider provider=new DaoAuthenticationProvider(userDetailsService);
//        //provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
//        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));//to implement the BCRYPT Password Encoder
//        return provider;
//
//        //So far,we are able to authenticate the users on the baiss of the username and the passwords stored in the database
//        //but we are storing the password in the database in the text format and that is the problem
//        //So,what we can do is :
//        //There are two ways to secure the password:
//        //1)Cryptography(Encryption:Store the password encrypted with a key and then when you have to verify then we can decrypt the password with that key and if that password matches with the password entered by the user then the user is verified otherwise it is not but there is one problem here suppose someone stole the key then all the passwords are leaked)
//        //2)Hashing(One Way Encryption:Hash is basically one way that means for every data we have only one hash value and we cannot get thte original password from its hash value because Hashing is one way only.So everytime the User enters a password,calculate its hash value and compare it with the hash values stored and if it matches then the user is authenticated otherwise it is not)
//        //We are going to use the Bcrypt Password Encoder which encrypts the passwrod by applying the Hashing Technique multiple times
//        //Now,we want to implement Bcrypt Encoder but before that we are creating a controller,service,repo for user registration
//        //Implementation of BCRYPT PASSWORD ENCODER:
//        //The Passwords stored in the database are in text format so copy the password from the database(from postgresql) and go to https://bcrypt-generator.com/ and save the updated bcrypted password in the database to be verified
//        //And Now to implement the Bcrypt Password go to UserService.java file
//        //But this is only for registration
//        //For Authentication->we just have to write :provider.setPasswordEncoder(new BCryptPasswordEncoder(12)); in the setPasswordEncoder(); (above)
//    }



    //-----------------------------------IMPLEMENTING JWT------------------------------------------------------
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
//    {
//
//        http.csrf(customizer->customizer.disable());
//        http.authorizeHttpRequests(request->request.requestMatchers("/register","/login").permitAll().anyRequest().authenticated());
//        http.httpBasic(Customizer.withDefaults());
//        http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
//        return http.build();
//    }
//    @Autowired
//    private UserDetailsService userDetailsService;
//    @Bean
//    public AuthenticationProvider authProvider()
//    {
//        DaoAuthenticationProvider provider=new DaoAuthenticationProvider(userDetailsService);
//        //provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
//        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
//        return provider;
//    }
    //Now,we have registered a User and now we will login and when the user is loggedIn then the server sends the JWT token to the user(client):
    //We have set the that the user does not need to send the credentials for login and for the register and this change has been done in the SecurityConfig.java file
    //In login,we have to check whether the credentials sent by the user are correct or not
    //Now in build in spring security,we have something called user password authentication token.
    //So every time it checks it,it'll verify your username password, it'll generate a token.
    //And what it returns is the authentication object.
    //See, ultimately when you send a request,
    //a request goes to the authentication manager.
    //From that it goes, it uses something called
    //authentication provider.
    //In our case, we are using a Dao authentication provider.
    //And this uses object of authentication, right?
    //So if you want to get this hold of this object,
    //we have to use object
    //of authentication manager, but we don't have it.
    //So I want one of the bean for authentication managers.
    //So that is why we are creating a bean of AuthenticationManager:
//    @Bean
//    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
//        return config.getAuthenticationManager();
//    }
    //SEE THE UserController.java file


//Implementing JWT Filter before other filters:

@Autowired
    private UserDetailsService userDetailsService;
@Autowired
private JwtFilter jwtFilter;
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
{

    http.csrf(customizer->customizer.disable());
    http.authorizeHttpRequests(request->request.requestMatchers("/register","/login").permitAll().anyRequest().authenticated());
    http.httpBasic(Customizer.withDefaults());
    http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
    //Now,we will create a new class:JwtFilter(SEE JwtFilter.java file)
    return http.build();
}

    @Bean
    public AuthenticationProvider authProvider()
    {
        DaoAuthenticationProvider provider=new DaoAuthenticationProvider(userDetailsService);
        //provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
        return provider;
    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
