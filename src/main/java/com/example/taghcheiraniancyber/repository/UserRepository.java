package com.example.taghcheiraniancyber.repository;

import com.example.taghcheiraniancyber.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Integer> {
    User findByUsernameAndPassword(String username,String password);
    User findByUsername(String username);
}
