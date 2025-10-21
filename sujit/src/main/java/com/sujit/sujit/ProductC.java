package com.sujit.sujit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductC {
    @Autowired
    Servidess ss;
    @RequestMapping("/products")
    public List<Product> getProd(){
        return ss.prod();
    }
    @RequestMapping("/{id}")
    public Product grtIdPro(@PathVariable int id){
        return ss.getP(id);
    }

    @PostMapping("/sujit")
    public void sujit(@RequestBody Product pp){
        ss.addProduct(pp);
    }
    @PutMapping("/sujit")
    public void update(@RequestBody Product pp){
        ss.getUpdate(pp);

    }
    @DeleteMapping("/sujit/{pid}")
    public  void delete(@PathVariable int pid){
        ss.deleteProd(pid);

    }
}
