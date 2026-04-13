package com.happie.backend.controller;

import com.happie.backend.entity.User;
import com.happie.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/test")
    public String test() {
        User user = new User();
        user.setName("Ngoc");
        user.setEmail("ngoc@gmail.com");
        user.setPassword("123456");

        userRepository.save(user);

        return "Saved to DB!";
    }
}