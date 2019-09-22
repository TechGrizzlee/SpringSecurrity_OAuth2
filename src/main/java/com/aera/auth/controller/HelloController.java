package com.aera.auth.controller;

import com.aera.auth.model.User;
import com.aera.auth.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("hello")
public class HelloController{

    @Autowired
    UserService userService;

    @RequestMapping("v")
    public String newTest(){
        return "Test Again.................. ";
    }

    @RequestMapping("test")
    public String test(){
        return "Hello Test Auth_new !!!";
    }

    @GetMapping("user")
    public User getUser(){
        return userService.getUsersList("firdous.ahmad@aeratechnology.com", "6EA48753_57DE_4B4E_A749_03C03908C860");
    }
}