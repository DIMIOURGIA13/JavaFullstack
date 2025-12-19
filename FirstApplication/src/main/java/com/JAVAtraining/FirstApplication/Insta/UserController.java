package com.JAVAtraining.FirstApplication.Insta;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private boolean active = false;

    @PostMapping("/login")
    public String login() {
        active = true;
        return "User is active";
    }

    @PostMapping("/logout")
    public String logout() {
        active = false;
        return "User is inactive";
    }

    @GetMapping("/status")
    public String status() {
        return active ? "User is active" : "User is inactive";
    }
}
