package com.sujit.sujit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class Servidess {
    @Autowired
    ProdRepo pp12;
//    List<Product>pp= new ArrayList<>(Arrays.asList(new Product(1,"sujit",300),new Product(2,"Jagan",3000)));

    public  Product getP(int id) {
      //  pp.stream()
        //        .filter((p->p.getId()==id))
          //      .findFirst().orElse(new Product(0,"fuck",0));
        return pp12.findById(id).orElse(new Product());
    }

    public List<Product> prod(){
        return pp12.findAll();


    }


    public void addProduct(Product pp) {
         pp12.save(pp);
    }

    public void getUpdate(Product pp1) {
      pp12.save(pp1);

    }

    public void deleteProd(int pid) {
       pp12.deleteById(pid);

    }
}
