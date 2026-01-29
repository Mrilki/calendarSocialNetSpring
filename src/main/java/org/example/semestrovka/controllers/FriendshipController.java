package org.example.semestrovka.controllers;

import org.example.semestrovka.dto.FriendDto;
import org.example.semestrovka.dto.FriendForm;
import org.example.semestrovka.dto.UserDto;
import org.example.semestrovka.services.FriendshipService;
import org.example.semestrovka.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/profile/{userId}")
public class FriendshipController {

    @Autowired
    FriendshipService friendshipService;
    @Autowired
    UserService userService;

    @GetMapping("/friends")
    public String getFriendsPage(@PathVariable Long userId, Model model) {
        UserDto user = userService.getUserById(userId);
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        boolean isOwner = username.equals(user.getUsername());
        model.addAttribute("currentUserId", userService.getUserByUsername(username).getId());
        model.addAttribute("userId", userId);
        model.addAttribute("isOwner", isOwner);
        
        if (isOwner) {
            List<FriendDto> pendingRequests = friendshipService.getPendingRequestsByUsername(username);
            model.addAttribute("pendingRequests", pendingRequests);
        }
        
        List<FriendDto> friends = friendshipService.getFriendsByUsername(user.getUsername());
        model.addAttribute("friends", friends);
        
        return "friends_page";
    }

    @PostMapping("/friend/add")
    public String addFriend(FriendForm friendForm) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Long currentUserId = userService.getUserByUsername(username).getId();
        friendshipService.addFriendship(friendForm, username);
        return "redirect:/profile/" + currentUserId + "/friends";
    }

    @PostMapping("/friend/delete")
    public String deleteFriend(@PathVariable Long userId, FriendForm friendForm) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        friendshipService.rejectFriendship(friendForm, username);
        return "redirect:/profile/" + userId + "/friends";
    }

    @PostMapping("/friend/accept")
    public String acceptFriend(@PathVariable Long userId, FriendForm friendForm) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        friendshipService.acceptFriendship(friendForm, username);
        return "redirect:/profile/" + userId + "/friends";
    }

    @PostMapping("/friend/type")
    public String updateFriendType(@PathVariable Long userId, FriendForm friendForm, @RequestParam boolean isBestFriend) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        friendshipService.updateFriendshipType(friendForm, username, isBestFriend);
        return "redirect:/profile/" + userId + "/friends";
    }
}
