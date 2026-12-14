package com.safura.doubtloop.controller;

import com.safura.doubtloop.dto.AuthResponse;
import com.safura.doubtloop.dto.LoginRequest;
import com.safura.doubtloop.dto.RegisterRequest;
import com.safura.doubtloop.service.AuthService;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request,
            HttpSession session) {

        AuthResponse response = authService.login(request);

        session.setAttribute("loggedInUser", response);

        return response;
    }

    @GetMapping("/me")
    public AuthResponse getCurrentUser(HttpSession session) {

        AuthResponse user = (AuthResponse) session.getAttribute("loggedInUser");

        if (user == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Please log in");
        }

        return user;
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "Logged out successfully";
    }
}