package com.smartsplit.controller;

import com.smartsplit.dto.LoginRequest;
import com.smartsplit.dto.RegisterRequest;
import com.smartsplit.entity.User;
import com.smartsplit.service.JwtService;
import com.smartsplit.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest req) {
        return userService.register(req);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest req) {
        User u = userService.getByEmail(req.getEmail());
        return jwtService.generate(u.getEmail());
    }
}
