package com.izak.auth.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.izak.auth.request.LoginRequest;



@Controller
public class AuthController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        System.out.println("loginPage");
        return "login";
    }

    @PostMapping("/authenticate")
    public String postAuthenticate(LoginRequest loginRequest) {
        System.out.println("Username: " + loginRequest.getUsername());
        System.out.println("Password: " + loginRequest.getPassword());

        return "index";
    }
    
    

    @GetMapping("/authenticate")
    public String getAuthenticate(@RequestParam String username, @RequestParam String password) {
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        return "index";
    }
    

    @GetMapping("/register")
    public String register() {
        return "register";
    }


}
