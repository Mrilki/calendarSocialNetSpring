package org.example.semestrovka.controllers;

import org.example.semestrovka.dto.ReportForm;
import org.example.semestrovka.services.PostService;
import org.example.semestrovka.services.ReportService;
import org.example.semestrovka.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ReportController {

    @Autowired
    PostService postService;
    @Autowired
    ReportService reportService;
    @Autowired
    UserService userService;

    @GetMapping("/report")
    public String reportCreatePage(@RequestParam Long postId, Model model) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        model.addAttribute("post", postService.getPostById(postId));
        model.addAttribute("currentUser", username);
        model.addAttribute("userId", userService.getUserByUsername(username).getId());
        if (!username.equals("anonymousUser")) {
            Long currentUserId = userService.getUserByUsername(username).getId();
            model.addAttribute("currentUserId", currentUserId);
        }
        return "create_report_page";
    }
    @PostMapping("/report")
    public String reportAdd(ReportForm reportForm, @RequestParam Long postId) {
        String name = SecurityContextHolder.getContext().getAuthentication().getName();
        reportService.addReport(reportForm, postId, name);
        return "redirect:/";
    }
}
