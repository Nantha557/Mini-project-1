package com.example.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.auth.model.User;
import com.example.auth.service.UserService;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String home() {
        return "forward:/index.html";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user, RedirectAttributes redirectAttrs) {
        User existingUser = userService.findByUsername(user.getUsername());

        if (existingUser != null) {
            redirectAttrs.addAttribute("message", "User already exists!");
            redirectAttrs.addAttribute("type", "error");
        } else {
            userService.save(user);
            redirectAttrs.addAttribute("message", "Registration successful!");
            redirectAttrs.addAttribute("type", "success");
        }

        return "redirect:/";
    }

    @PostMapping("/login")
    public String loginUser(@ModelAttribute User user, RedirectAttributes redirectAttrs) {
        User existingUser = userService.findByUsernameAndPassword(user.getUsername(), user.getPassword());

        if (existingUser != null) {
            redirectAttrs.addAttribute("message", "Login successful!");
            redirectAttrs.addAttribute("type", "success");
            return "redirect:/personal-info.html";
        } else {
            redirectAttrs.addAttribute("message", "Invalid username or password");
            redirectAttrs.addAttribute("type", "error");
            return "redirect:/";
        }
    }
}
