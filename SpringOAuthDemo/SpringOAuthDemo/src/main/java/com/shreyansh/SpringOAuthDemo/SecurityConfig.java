package com.shreyansh.SpringOAuthDemo;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig
{
    //Implementing Google OAuth2 Login:
    //If our application is allowing the google to have the login,then we need to have the developer account or developer console
    //Get credentials from Google Cloud Console:
    //APIs & Services → Credentials → Create Credentials → OAuth client ID
    //Complete OAuth consent screen (first time only)
    //App type: Web application
    //Set redirect URI: http://localhost:8000/login/oauth2/code/google
    //Get Client ID and Client Secret
    //Add to application.properties:
    //properties   spring.security.oauth2.client.registration.google.client-id=YOUR_ID
    //spring.security.oauth2.client.registration.google.client-secret=YOUR_SECRET

    //Similarly,the properties can be added for the github as well in the application.properties file(SEE Apllication.properties file)
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
    {
        http.authorizeHttpRequests(auth->auth.anyRequest().authenticated())
                .oauth2Login(Customizer.withDefaults());

        return http.build();
    }
}
