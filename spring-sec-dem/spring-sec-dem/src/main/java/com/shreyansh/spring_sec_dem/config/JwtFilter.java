package com.shreyansh.spring_sec_dem.config;

import com.shreyansh.spring_sec_dem.service.JwtService;
import com.shreyansh.spring_sec_dem.service.MyUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter
{
    //CONTENT OF HttpServletReqeust Object AND THE Header:https://claude.ai/share/7e80e5d0-4081-435b-83df-fb60c75b6bf2(Read this chat)


        @Autowired
        JwtService jwtService;

        @Autowired
        ApplicationContext context;

        @Override
        protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException
        {

            String authHeader = request.getHeader("Authorization");
            String token = null;
            String userName = null;

            if(authHeader != null && authHeader.startsWith("Bearer "))//agr token hi nhi hua toh woh check kiya h yha pe)
            {
                token = authHeader.substring(7);
                userName = jwtService.extractUserName(token);
            }

            if(userName != null && SecurityContextHolder.getContext().getAuthentication()==null)//agr pehle si hi authentication object  h toh dobarraa authenticate nhi krenge
            {

                UserDetails userDetails = context.getBean(MyUserDetailsService.class).loadUserByUsername(userName);
                if(jwtService.validateToken(token, userDetails))
                {
                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }
            filterChain.doFilter(request, response);
        }
}
