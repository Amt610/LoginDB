package com.example.chatbotapplicatation.logindb.controller;

import com.example.chatbotapplicatation.logindb.model.User;
import com.example.chatbotapplicatation.logindb.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class UserController {
    private UserRepository userRepository;

    public UserController(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    //Get all User Data
    @GetMapping("/users")
    public List<User> getAllUser(){
       return userRepository.findAll();
    }
    @PostMapping("/register")
    public String RegisterUser(@RequestBody User user){
        User existUser=userRepository.findByEmail(user.getEmail());

        if (existUser!=null){
            return "Email Registered";
        }
        userRepository.save(user);
        return "User Account Created";
    }


    @PostMapping("/login")
    public String LoginUser(@RequestBody User user){
        User existUser=userRepository.findByEmail(user.getEmail());

        if (existUser==null){
            return "User not Registered";
        }

        if (existUser.getPassword().equals(user.getPassword())){
            return "Login Successfully";
        }else {
            return "Invalid User";
        }
    }
}
