package com.ps.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ps.entity.*;
import com.ps.repository.EmpRepo;

@Service
public class UserService {
    @Autowired
    private EmpRepo repo;
    public void addUser(User u){
        repo.save(u);
    }
    public User findByUserName(String userName) {
        return repo.findByUserName(userName);
    }
}
