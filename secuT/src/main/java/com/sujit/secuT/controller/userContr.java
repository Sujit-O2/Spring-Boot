package com.sujit.secuT.controller;

import com.sujit.secuT.model.User;
import com.sujit.secuT.services.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class userContr {
    @Autowired
    userService uu;
    BCryptPasswordEncoder enc=new BCryptPasswordEncoder(12);
    @PostMapping("/users")
    public User regisUser(@RequestBody User user){
        user.setPassword(enc.encode(user.getPass()));
        return uu.putUser(user);

    }
    @PostMapping("/login")
    public String login(@RequestBody User user){
       return uu.verify(user);
    }
}
