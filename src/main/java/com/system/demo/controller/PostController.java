package com.system.demo.controller;

import com.system.demo.model.Post;
import com.system.demo.repository.PostRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class PostController {

    private final PostRepository postRepository;

    public PostController(PostRepository postRepository) {
        this.postRepository = postRepository;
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
    public String createPostPage() {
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
    public Post createPostAPI(@RequestBody Post post) {
        if (post.getAuthorAlias() == null || post.getAuthorAlias().trim().isEmpty()) {
            post.setAuthorAlias("Anonymous Scholar");
        }
        if (post.getCategory() == null || post.getCategory().trim().isEmpty()) {
            post.setCategory("Academics");
        }
        return postRepository.save(post);
    }
}