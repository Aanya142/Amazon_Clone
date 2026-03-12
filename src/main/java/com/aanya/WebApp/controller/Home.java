package com.aanya.WebApp.controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Home {

    @RequestMapping("/")

    public String greet(){

        return "Welcome To Telusko";
    }

    @RequestMapping("/about")
    public String about(){
        return "Hello";
    }
}
