package com.sujit.secuT.repo;

import com.sujit.secuT.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface repo extends JpaRepository<User,Integer> {
    public User getByUsername(String username);
}
