package org.example.semestrovka.controllers;

import org.example.semestrovka.dto.PostDto;
import org.example.semestrovka.dto.PostForm;
import org.example.semestrovka.services.ExchangeRateService;
import org.example.semestrovka.services.PostService;
import org.example.semestrovka.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PostController {
    @Autowired
    private PostService postService;
    @Autowired
    private UserService userService;


    @PostMapping("/posts")
    public String addPost(PostForm postForm) {
        String name = SecurityContextHolder.getContext().getAuthentication().getName();
        postService.addPost(postForm, name);
        return "redirect:/posts";
    }

    @GetMapping("/posts")
    public String addPostPage(Model model) {
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        model.addAttribute("currentUserId", userService.getUserByUsername(currentUsername).getId());
        return "create_post";
    }

    @PostMapping("/posts/{postId}/delete")
    public String deletePost(@PathVariable Long postId) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Long userId = userService.getUserByUsername(username).getId();
        postService.deletePost(postId, username);
        return "redirect:/profile/" + userId;
    }

    @GetMapping("/posts/{postId}/edit")
    public String editPostPage(@PathVariable Long postId, Model model) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        model.addAttribute("currentUserId", userService.getUserByUsername(username).getId());
        PostDto post = postService.getPostById(postId);

        if (!post.getAuthor().getUsername().equals(username)) {
            return "error/403";
        }
        
        model.addAttribute("post", post);
        return "edit_post";
    }

    @PostMapping("/posts/{postId}/edit")
    public String editPost(@PathVariable Long postId, PostForm postForm) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        postService.updatePost(postId, postForm, username);
        return "redirect:/profile/" + userService.getUserByUsername(username).getId();
    }
}
