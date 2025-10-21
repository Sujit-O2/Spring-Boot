package com.sujit.sujitShopProj.service;

import com.sujit.sujitShopProj.model.products;
import com.sujit.sujitShopProj.repoo.prodrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class ServiceLayerp {
    @Autowired
    prodrepo pp;
//    List<products> prod=new ArrayList<>(Arrays.asList(new products(101,"sujit",200000),
//            new products(102,"jagan",39809)));
    public List<products> getProd(){

//        return prod;
        return pp.findAll();
    }

    public products getProductById(int pid) {
//         return prod.stream()
//                 .filter(p->p.getPid()==pid)
//                 .findFirst().get();
        return pp.findById(pid).orElse(new products());

    }


    public void addproduct(products pp) {

//        prod.add(pp);
        this.pp.save(pp);
    }

    public void updateProduct(products pp) {
//        for(int i=0;i<prod.size();i++){
//            if(prod.get(i).getPid()==pp.getPid()){
//                prod.set(i,pp);
//            }
//        }
        this.pp.save(pp);
    }

    public void deletePdct(products pp) {
//        for(int i=0;i<prod.size();i++){
//            if(prod.get(i).getPid()==pp.getPid()){
//                prod.remove(i);
//            }
//        }
        this.pp.delete(pp);
    }
}
