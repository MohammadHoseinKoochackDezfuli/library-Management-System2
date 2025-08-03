package com.example.taghcheiraniancyber.controller;

import com.example.taghcheiraniancyber.dto.MessageDto;
import com.example.taghcheiraniancyber.dto.UserSaveDto;
import com.example.taghcheiraniancyber.model.User;
import com.example.taghcheiraniancyber.service.UserSerivce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@CrossOrigin(allowedHeaders = "*",origins = "*")
public class UserController {
    @Autowired
    private UserSerivce userSerivce;
    @GetMapping("/list")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public List<User> list()
    {
        return  userSerivce.findAll();
    }
    @PostMapping("/save")
    public ResponseEntity<MessageDto> register(@RequestBody UserSaveDto userSaveDto) {
        if (userSerivce.existsByUsername(userSaveDto.getUsername())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new MessageDto("Username already exites"));
        } else {
            userSerivce.save(userSaveDto.convertUserDtoToUser());
            return ResponseEntity.status(HttpStatus.OK)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new MessageDto("user registered successfully"));
        }
    }
    @PostMapping("/login")
    public UserSaveDto login(@RequestParam String username,@RequestParam String password)
    {
        User byUsernameAndPassword=userSerivce.findByUsernameAndPassword(username,password);
        if (byUsernameAndPassword==null)
        {
            return null;
        }
        return UserSaveDto.convertUserToUser(byUsernameAndPassword);
    }
}
