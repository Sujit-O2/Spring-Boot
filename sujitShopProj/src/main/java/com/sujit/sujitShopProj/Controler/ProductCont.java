package com.sujit.SujitProject.Controler;

import com.sujit.sujitShopProj.model.products;
import com.sujit.sujitShopProj.service.ServiceLayerp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
public class ProductCont {
    @Autowired
    ServiceLayerp ss;
    @RequestMapping("/suj")
    public List<products> Getp(){

        return  ss.getProd() ;
    }
    @GetMapping("/suj/{pid}")
    public products getProductById(@PathVariable int pid){
        return ss.getProductById(pid);
    }
    @PostMapping("/suj/prd")
    public void suj(@RequestBody products pp){
        ss.addproduct(pp);
        System.out.println(pp);
    }
    @PutMapping("/suj")
    public products pps(@RequestBody products pp){
        ss.updateProduct(pp);
        return pp;

    }
    @DeleteMapping("/suj")
    public void dele(@RequestBody products pp){
        ss.deletePdct(pp);

    }
}
