package com.system.demo.controller;

import com.system.demo.model.User;
import com.system.demo.repository.PostRepository;
import com.system.demo.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public AdminController(UserRepository userRepository, PostRepository postRepository) {
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    @GetMapping("/Dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        User loggedInUser = (User) session.getAttribute("loggedInUser");
        if (loggedInUser == null || !"ADMIN".equalsIgnoreCase(loggedInUser.getRole())) {
            return "redirect:/login";
        }
        model.addAttribute("adminName", loggedInUser.getUsername());
        model.addAttribute("pendingUsers", userRepository.findByApprovedFalse());
        model.addAttribute("approvedUsers", userRepository.findByApprovedTrue());
        model.addAttribute("pendingPosts", postRepository.findByApprovedFalse());
        return "Dashboard";
    }

    // Approve user with a selected role from dropdown
    @PostMapping("/users/approve/{id}")
    public String approveUser(@PathVariable Long id, @RequestParam("role") String role) {
        userRepository.findById(id).ifPresent(user -> {
            user.setApproved(true);
            user.setRole(role); // Sets ADMIN, STUDENT, or FACULTY
            userRepository.save(user);
        });
        return "redirect:/admin/Dashboard";
    }

    // Revoke approval so user goes back to pending
    @PostMapping("/users/revoke/{id}")
    public String revokeUser(@PathVariable Long id) {
        userRepository.findById(id).ifPresent(user -> {
            user.setApproved(false);
            userRepository.save(user);
        });
        return "redirect:/admin/Dashboard";
    }

    // Cancel / Delete user request
    @PostMapping("/users/cancel/{id}")
    public String cancelUser(@PathVariable Long id) {
        userRepository.findById(id).ifPresent(userRepository::delete);
        return "redirect:/admin/Dashboard";
    }

    // Approve post request
    @PostMapping("/posts/approve/{id}")
    public String approvePost(@PathVariable Long id) {
        postRepository.findById(id).ifPresent(post -> {
            post.setApproved(true);
            postRepository.save(post);
        });
        return "redirect:/admin/Dashboard";
    }

    // Cancel / Delete post request
    @PostMapping("/posts/cancel/{id}")
    public String cancelPost(@PathVariable Long id) {
        postRepository.findById(id).ifPresent(postRepository::delete);
        return "redirect:/admin/Dashboard";
    }
}