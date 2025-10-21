package com.sujit.sujitShopProj.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.stereotype.Component;

//@Data
//@AllArgsConstructor
@Component
@Entity
public class products {
    @Id
    private int pid;
    private String proNa;
    private int price;

    public products() {
    }

    public int getPid() {
        return pid;
    }

//    public void setPid(int pid) {
//        this.pid = pid;
//    }

    public String getProNa() {
        return proNa;
    }

//    public void setProNa(String proNa) {
//        this.proNa = proNa;
//    }

    public int getPrice() {
        return price;
    }

//    public void setPrice(int price) {
//        this.price = price;
//    }

    public products(int pid, String proNa, int price) {
        this.pid = pid;
        this.proNa = proNa;
        this.price = price;
    }

    @Override
    public String toString() {
        return "products{" +
                "pid=" + pid +
                ", proNa='" + proNa + '\'' +
                ", price=" + price +
                '}';
    }
}
