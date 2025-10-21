package com.sujit.secuT.controller;

import com.sujit.secuT.model.suudent;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class cntr {
    List<suudent> ss=new ArrayList<>(List.of(
       new suudent(1,"sujit",20)  ,
       new suudent(2,"jagan",20)
    ));
    @RequestMapping("/")
    public String sujit (HttpServletRequest rq){

        return "sujit Swain "+rq.getSession().getId();
    }
    @RequestMapping("/csrf_token")
    public CsrfToken getToken(HttpServletRequest req){

        return (CsrfToken) req.getAttribute("_csrf");
    }
    @PostMapping("/student")
    public suudent suu(@RequestBody suudent suud ){
        ss.add(suud);
        return suud;




    }
    @GetMapping("/student")
    public List<suudent> suuu(){
        return ss;
    }
}
