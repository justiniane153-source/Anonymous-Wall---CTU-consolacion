package com.system.demo.controller;

import com.system.demo.model.User;
import com.system.demo.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/register")
public class RegisterController {
    private final UserRepository userRepository;

    public RegisterController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public String showRegisterPage() {
        return "register";
    }

    @PostMapping
    public String registerUser(@RequestParam("authName") String name,
                               @RequestParam("authEmail") String email,
                               @RequestParam("authId") String studentId,
                               @RequestParam("authPassword") String password,
                               Model model) {
        if (!email.endsWith("@gmail.com")) {
            model.addAttribute("error", "Please use a valid Gmail address.");
            return "register";
        }
        if (userRepository.findByUsername(name).isPresent()) {
            model.addAttribute("error", "An account with this full name already exists.");
            return "register";
        }
        if (userRepository.findByEmail(email).isPresent()) {
            model.addAttribute("error", "This email address is already registered.");
            return "register";
        }
        if (userRepository.findByStudentId(studentId).isPresent()) {
            model.addAttribute("error", "This Student ID is already registered.");
            return "register";
        }
        User newUser = new User();
        newUser.setUsername(name);
        newUser.setEmail(email);
        newUser.setStudentId(studentId);
        newUser.setPassword(password);
        newUser.setRole("STUDENT");
        newUser.setApproved(false);
        userRepository.save(newUser);
        return "redirect:/?registered=true";
    }
}