package com.sujit.secuT.Security;

import com.sujit.secuT.services.JWTService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class jwtFilter extends OncePerRequestFilter {
    @Autowired
    private JWTService jwtService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String auth=request.getHeader("Authorization");
        String token=null;
        String username=null;
        if(auth!=null&&auth.startsWith("Bearer")){
            token=auth.substring(7);

        }
        if(username!=null&& SecurityContextHolder.getContext().getAuthentication()==null){
//            if()
        }

    }
}
