package org.example.semestrovka.controllers;

import org.example.semestrovka.dto.PostDto;
import org.example.semestrovka.services.ExchangeRateService;
import org.example.semestrovka.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.example.semestrovka.services.PostService;

import java.util.List;

@Controller
public class MainController {

    @Autowired
    private PostService postService;

    @Autowired
    private ExchangeRateService exchangeRateService;
    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String getMainPage(@RequestParam(required = false) Long hashtagId,
                            @RequestParam(required = false) String currency,
                            Model model) {
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        model.addAttribute("currentUserId", userService.getUserByUsername(currentUsername).getId());

        List<PostDto> posts;
        
        if (hashtagId != null) {
            posts = postService.getAvailablePostsByHashtag(currentUsername, hashtagId);
            model.addAttribute("selectedHashtagId", hashtagId);
        } else {
            posts = postService.getAvailablePosts(currentUsername);
        }

        if (currency != null && !currency.equals("RUB")) {
            var rates = exchangeRateService.getExchangeRate("RUB");
            model.addAttribute("exchangeRate", rates.getConversionRates().get(currency));
            model.addAttribute("selectedCurrency", currency);
        }
        
        model.addAttribute("posts", posts);
        model.addAttribute("currentUser", currentUsername);
        return "main_page";
    }
}
