package com.system.demo.controller;

import com.system.demo.model.User;
import com.system.demo.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private final UserRepository userRepository;

    public LoginController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam("username") String loginIdentifier,
                            @RequestParam("password") String password,
                            HttpSession session,
                            Model model) {
        User user = userRepository.findByUsernameOrEmail(loginIdentifier, loginIdentifier).orElse(null);
        if (user == null) {
            model.addAttribute("error", "Invalid username or email.");
            return "login";
        }
        if (!user.getPassword().equals(password)) {
            model.addAttribute("error", "Wrong password. Please try again.");
            return "login";
        }
        if (!user.isApproved()) {
            model.addAttribute("error", "Your account is pending admin approval.");
            return "login";
        }
        session.setAttribute("loggedInUser", user);
        if ("ADMIN".equalsIgnoreCase(user.getRole())) {
            return "redirect:/admin/Dashboard";
        }
        return "redirect:/AW";
    }

    @RequestMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/index";
    }
}