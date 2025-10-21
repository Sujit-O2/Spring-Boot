package com.sujit.sujitShopProj.Controler;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//@Controller
@RestController
public class jaga {
    @RequestMapping("/")
//    @ResponseBody
    public String sij(){
        return "sujit Swain";
    }

    @RequestMapping("/about")
    public String sujit(){
        return "I love you baby";
    }
}
