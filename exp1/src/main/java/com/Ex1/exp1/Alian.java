package com.Ex1.exp1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Alian  {
    @Autowired
            @Qualifier("desktop")
jagan ll;//field injuction
//    Alian(laptop lap){//construction injuction
//        this.ll=lap;
//    }
//    @Autowired
//    public void setLaptop(laptop ll){//setter injuction
//        this.ll=ll;
//    }
    public void coad(){
        System.out.println("Sujit swain");
        ll.compile();
    }
}
