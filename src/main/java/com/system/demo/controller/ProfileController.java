package com.system.demo.controller;

import com.system.demo.model.User;
import com.system.demo.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ProfileController {
    private final UserRepository userRepository;

    public ProfileController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/profile/update")
    public String updateProfile(@ModelAttribute User updatedUser,
                                HttpServletRequest request,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        User loggedInUser = (User) session.getAttribute("loggedInUser");
        if (loggedInUser == null) {
            return "redirect:/login";
        }

        User user = userRepository.findById(loggedInUser.getId()).orElse(null);
        if (user != null) {
            // Update nickname if provided
            String updatedNickname = request.getParameter("nickname");
            if (updatedNickname != null) {
                user.setNickname(updatedNickname);
            }

            // If user is Faculty, allow updating department
            if ("FACULTY".equalsIgnoreCase(user.getRole())) {
                String updatedDept = request.getParameter("department");
                if (updatedDept != null && !updatedDept.isBlank()) {
                    user.setDepartment(updatedDept);
                }
            }

            userRepository.save(user);
            session.setAttribute("loggedInUser", user);
            redirectAttributes.addFlashAttribute("successMessage", "Profile updated successfully!");
        }

        return "javascript:history.back()";
    }
}