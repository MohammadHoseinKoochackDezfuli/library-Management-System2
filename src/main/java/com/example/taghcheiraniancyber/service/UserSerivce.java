package com.example.taghcheiraniancyber.service;

import com.example.taghcheiraniancyber.model.User;

import java.util.List;

public interface UserSerivce {
    void save(User user);
    User findByUsernameAndPassword(String username,String password);
    List<User> findAll();
    boolean existsByUsername(String username);
}
