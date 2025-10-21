package com.sujit.secuT.services;

import com.sujit.secuT.model.User;
import com.sujit.secuT.model.myuserdeta;
import com.sujit.secuT.repo.repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyuserDet implements UserDetailsService {
    @Autowired
    repo rr;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.printf("hii");
        User user=rr.getByUsername(username);
        System.out.println("Loading user: " + username);


        if(user==null){
            System.out.printf("fucl");
        }


        return new myuserdeta(user);
    }
}
