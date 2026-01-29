package org.example.semestrovka.controllers;

import org.example.semestrovka.dto.UserForm;
import org.example.semestrovka.services.SignUpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class SignUpController {

    @Autowired
    private SignUpService signUpService;

    @GetMapping("/signUp")
    public String getSignUpPage(Model model) {
        return "sign_up_page";
    }

    @PostMapping("/signUp")
    public String signUp(UserForm userForm, Model model) {
        try {
            signUpService.addUser(userForm);
            return "redirect:/signIn";
        } catch (ResponseStatusException e) {
            model.addAttribute("error", e.getReason());
            return "sign_up_page";
        }
    }
}
