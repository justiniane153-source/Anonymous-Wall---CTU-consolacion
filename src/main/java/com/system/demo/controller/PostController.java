package com.system.demo.controller;

import com.system.demo.model.Post;
import com.system.demo.model.User;
import com.system.demo.repository.PostRepository;
import com.system.demo.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class PostController {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostController(PostRepository postRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    @GetMapping({"/", "/index"})
    public String index() {
        return "index";
    }

    @GetMapping("/AW")
    public String homeFeed(Model model, HttpSession session) {
        model.addAttribute("posts", postRepository.findByApprovedTrue());
        model.addAttribute("loggedInUser", session.getAttribute("loggedInUser"));
        return "AW";
    }

    @GetMapping("/post")
    public String createPostPage(Model model, HttpSession session) {
        model.addAttribute("loggedInUser", session.getAttribute("loggedInUser"));
        return "post";
    }

    @GetMapping("/explore")
    public String explorePage() {
        return "explore";
    }

    @GetMapping("/saved")
    public String savedPage() {
        return "saved";
    }

    @GetMapping({"/guidelines", "/guideline"})
    public String guidelinesPage() {
        return "guidelines";
    }

    @GetMapping("/api/posts")
    @ResponseBody
    public List<Post> getAllPostsAPI() {
        return postRepository.findByApprovedTrue();
    }

    @PostMapping("/api/AW")
    @ResponseBody
    public Post createPostAPI(@RequestBody Post post, HttpSession session) {
        String mode = post.getDisplayMode() != null ? post.getDisplayMode().trim().toUpperCase() : "ANONYMOUS";
        User currentUser = resolveSessionUser(session);

        if ("NAME".equals(mode) && currentUser != null && currentUser.getUsername() != null && !currentUser.getUsername().isBlank()) {
            post.setDisplayMode("NAME");
            post.setAuthorAlias(currentUser.getUsername().trim());
        } else if ("NICKNAME".equals(mode) && currentUser != null && currentUser.getNickname() != null && !currentUser.getNickname().isBlank()) {
            post.setDisplayMode("NICKNAME");
            post.setAuthorAlias(currentUser.getNickname().trim());
        } else {
            post.setDisplayMode("ANONYMOUS");
            post.setAuthorAlias("Anonymous Scholar");
        }

        if (post.getCategory() == null || post.getCategory().trim().isEmpty()) {
            post.setCategory("Academics");
        }
        return postRepository.save(post);
    }

    private User resolveSessionUser(HttpSession session) {
        Object sessionUser = session.getAttribute("loggedInUser");
        if (sessionUser instanceof User user) {
            return userRepository.findById(user.getId()).orElse(user);
        }
        if (sessionUser instanceof String username && !username.isBlank()) {
            return userRepository.findByUsername(username).orElse(null);
        }
        return null;
    }
}