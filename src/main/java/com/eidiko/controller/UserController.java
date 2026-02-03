package com.eidiko.controller;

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
public class UserController {
    private final UserEntityService userEntityService;

    @PostMapping("/createUser")
    public String onClickRegister (UserEntity userEntity) {
        userEntityService.createUserEntity(userEntity);
        return "redirect:/login";
    }

    @GetMapping("/profile")
    public String onClickProfile(@AuthenticationPrincipal User user, Model model) {
        UserEntity userEntity = userEntityService.fetchUserEntityDetails(user.getUsername());
        model.addAttribute("user", userEntity);
        return "profile";
    }

    @GetMapping("/demo")
    public String onClickDemo() {
        return "demo";
    }
}
