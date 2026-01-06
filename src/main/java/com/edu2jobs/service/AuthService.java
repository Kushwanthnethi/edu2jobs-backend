package com.edu2jobs.service;

import com.edu2jobs.dto.auth.AuthResponse;
import com.edu2jobs.entity.RefreshToken;
import com.edu2jobs.entity.User;
import com.edu2jobs.repository.UserRepository;
import com.edu2jobs.security.JwtService;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Collections;

@Service
@Transactional
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final PasswordEncoder passwordEncoder;

    @Value("${google.client-id}")
    private String googleClientId;

    public AuthService(
            AuthenticationManager authenticationManager,
            UserRepository userRepository,
            JwtService jwtService,
            RefreshTokenService refreshTokenService,
            PasswordEncoder passwordEncoder
    ) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
        this.passwordEncoder = passwordEncoder;
    }

    // ================= LOGIN =================
    public AuthResponse login(String email, String password) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, password)
        );

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String accessToken = jwtService.generateToken(
                user.getUserId(),
                user.getEmail(),
                user.getRole()
        );

        RefreshToken refreshToken =
                refreshTokenService.createRefreshToken(user);

        return new AuthResponse(
                accessToken,
                refreshToken.getRefreshToken(),
                user.getRole()
        );
    }

    // ================= SIGNUP =================
    public AuthResponse signup(String name, String email, String rawPassword) {

        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already registered");
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(rawPassword));
        user.setRole("ROLE_USER");
        user.setCreatedAt(LocalDateTime.now());

        userRepository.save(user);

        return login(email, rawPassword);
    }

    
        // ================= GOOGLE LOGIN =================
        public AuthResponse loginWithGoogle(String idTokenString) {

        try {
                GoogleIdTokenVerifier verifier =
                new GoogleIdTokenVerifier.Builder(
                        new NetHttpTransport(),
                        GsonFactory.getDefaultInstance()
                )
                .setAudience(Collections.singletonList(googleClientId))
                .build();

                GoogleIdToken idToken = verifier.verify(idTokenString);

                if (idToken == null) {
                throw new RuntimeException("Invalid Google ID token");
                }

                GoogleIdToken.Payload payload = idToken.getPayload();

                String email = payload.getEmail();
                String name = (String) payload.get("name");

                User user = userRepository.findByEmail(email)
                .orElseGet(() -> {
                        User newUser = new User();
                        newUser.setEmail(email);
                        newUser.setName(name);
                        newUser.setRole("ROLE_USER");
                        newUser.setCreatedAt(LocalDateTime.now());
                        return userRepository.save(newUser);
                });

                String accessToken = jwtService.generateToken(
                user.getUserId(),
                user.getEmail(),
                user.getRole()
                );

                RefreshToken refreshToken =
                refreshTokenService.createRefreshToken(user);

                return new AuthResponse(
                accessToken,
                refreshToken.getRefreshToken(),
                user.getRole()
                );

        } catch (Exception e) {
                throw new RuntimeException("Google authentication failed", e);
        }
        }

    // ================= REFRESH =================
    public AuthResponse refresh(String refreshTokenValue) {

        RefreshToken refreshToken =
                refreshTokenService.validateRefreshToken(refreshTokenValue);

        User user = refreshToken.getUser();

        String newAccessToken = jwtService.generateToken(
                user.getUserId(),
                user.getEmail(),
                user.getRole()
        );

        return new AuthResponse(
                newAccessToken,
                refreshToken.getRefreshToken(),
                user.getRole()
        );
    }

    public void logout(User user) {
        refreshTokenService.revokeUserTokens(user);
    }
}
