package com.sujit.secuT.services;

import com.sujit.secuT.model.User;
import com.sujit.secuT.repo.repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class userService {
    @Autowired
    repo rr;
    @Autowired
    AuthenticationManager auth;
    @Autowired
    JWTService jwtService;
    public User putUser(User user){

        return rr.save(user);
    }

    public String verify(User user) {
        Authentication auth1=auth.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPass()));
        if(auth1.isAuthenticated())
        return  jwtService.generateToken(user);
        else return "fail";
    }
}
