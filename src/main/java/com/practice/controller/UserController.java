package com.practice.controller;

import com.practice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class UserController {

    private UserService userService;


    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    public void createUser(String user){
        userService.addUser(user);
        System.out.println("User created: " + user);
    }

    public void ListUsers(){
        List<String> users = userService.getAllUsers();
        System.out.println("Users: " + users);
    }
}
