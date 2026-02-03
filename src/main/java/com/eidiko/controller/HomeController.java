package com.eidiko.controller;

import com.eidiko.dto.LoginDTO;
import com.eidiko.entity.UserEntity;
import com.eidiko.service.UserEntityService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final UserEntityService userEntityService;

    @GetMapping("/register")
    public String onClickRegister(Model model) {
        model.addAttribute("user", new UserEntity());
        return "register";
    }

    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("loginDTO", new LoginDTO());
        return "login";
    }

    @GetMapping("/dashboard")
    public String homePage() {
        return "dashboard";
    }
}
