package com.sujit.sujitShopProj.repoo;

import com.sujit.sujitShopProj.model.products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface prodrepo extends JpaRepository<products,Integer> {

}

