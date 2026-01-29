package org.example.semestrovka.controllers;

import org.example.semestrovka.dto.PostDto;
import org.example.semestrovka.dto.UserDto;
import org.example.semestrovka.models.Hashtag;
import org.example.semestrovka.models.enam.FriendshipType;
import org.example.semestrovka.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
public class ProfileController {
    @Autowired
    private UserService userService;
    @Autowired
    private PostService postService;
    @Autowired
    private FriendshipService friendshipService;
    @Autowired
    private HashtagService hashtagService;
    @Autowired
    private ExchangeRateService exchangeRateService;

    @GetMapping("/profile/{userId}")
    public String getProfilePage(@PathVariable Long userId,
                               @RequestParam(required = false) Long hashtagId,
                               @RequestParam(required = false) String currency,
                               Model model) {
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        UserDto user = userService.getUserById(userId);
        List<PostDto> posts;
        List<Hashtag> userHashtags = hashtagService.getUserHashtags(userId);
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        model.addAttribute("currentUserId", userService.getUserByUsername(username).getId());

        if (hashtagId != null) {
            posts = postService.getProfilePostsByHashtag(userId, currentUsername, hashtagId);
            model.addAttribute("selectedHashtagId", hashtagId);
        } else {
            posts = postService.getProfilePosts(userId, currentUsername);
        }

        if (currency != null && !currency.equals("RUB")) {
            var rates = exchangeRateService.getExchangeRate("RUB");
            model.addAttribute("exchangeRate", rates.getConversionRates().get(currency));
            model.addAttribute("selectedCurrency", currency);
        }

        boolean isOwner = currentUsername.equals(user.getUsername());
        Optional<FriendshipType> friendshipType = friendshipService.getFriendshipType(currentUsername, user.getUsername());

        model.addAttribute("user", user);
        model.addAttribute("posts", posts);
        model.addAttribute("isOwner", isOwner);
        model.addAttribute("friendshipType", friendshipType.orElse(null));
        model.addAttribute("currentUser", currentUsername);
        model.addAttribute("userHashtags", userHashtags);

        return "profile_page";
    }
}
