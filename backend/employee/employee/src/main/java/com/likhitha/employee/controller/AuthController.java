package com.likhitha.employee.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam("username") String username,
                            @RequestParam("password") String password) {

        if (username != null) username = username.trim();
        if (password != null) password = password.trim();

        if ("admin".equals(username) && "admin19".equals(password)) {
            return "redirect:/home";
        }

        return "login"; // invalid credentials
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }
}