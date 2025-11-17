package com.ps.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ps.entity.User;

@Repository
public interface EmpRepo extends JpaRepository<User,Integer> {

    User findByUserName(String userName);
    
}