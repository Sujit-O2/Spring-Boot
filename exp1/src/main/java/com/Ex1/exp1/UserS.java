package com.Ex1.exp1;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class UserS {
    @RequestMapping("/")
    public String sujit(){
        return "Hello Mahadev";
    }
}
