package com.edu2jobs.controller;

import com.edu2jobs.dto.auth.AuthResponse;
import com.edu2jobs.dto.auth.GoogleAuthRequest;
import com.edu2jobs.dto.auth.LoginRequest;
import com.edu2jobs.dto.auth.SignupRequest;
import com.edu2jobs.entity.User;
import com.edu2jobs.repository.UserRepository;
import com.edu2jobs.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;

    public AuthController(
            AuthService authService,
            UserRepository userRepository
    ) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    // ========= SIGNUP =========
    @PostMapping("/signup")
    public AuthResponse signup(@Valid @RequestBody SignupRequest request) {
        return authService.signup(
                request.getName(),
                request.getEmail(),
                request.getPassword()
        );
    }

    // ========= LOGIN =========
    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(
                request.getEmail(),
                request.getPassword()
        );
    }

    // ========= GOOGLE LOGIN =========
    @PostMapping("/google")
    public AuthResponse googleLogin(
            @Valid @RequestBody GoogleAuthRequest request
    ) {
        return authService.loginWithGoogle(request.getIdToken());
    }

    // ========= REFRESH =========
    @PostMapping("/refresh")
    public AuthResponse refresh(@RequestParam String refreshToken) {
        return authService.refresh(refreshToken);
    }

    // ========= LOGOUT =========
    @PostMapping("/logout")
    public void logout(Principal principal) {
        User user = userRepository
                .findByEmail(principal.getName())
                .orElseThrow();
        authService.logout(user);
    }
}
