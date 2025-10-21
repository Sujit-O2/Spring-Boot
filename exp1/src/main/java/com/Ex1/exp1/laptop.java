package com.Ex1.exp1;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class laptop implements jagan{
    public void compile(){
        System.out.println("compiling");
    }
}
