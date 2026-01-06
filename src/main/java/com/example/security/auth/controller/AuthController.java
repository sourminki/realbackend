package com.example.security.auth.controller;

import com.example.security.auth.dto.AuthDTO;
import com.example.security.auth.entity.UserEntity;
import com.example.security.auth.repository.UserRepository;
import com.example.security.auth.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/Timo/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    private final UserRepository repository;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthDTO dto) {
        userService.register(dto);
        return ResponseEntity.ok().body(Map.of("message", "회원가입 성공"));
    }

    @CrossOrigin(origins = "*")
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody AuthDTO dto) {
        String token = userService.login(dto);
        log.info("발급된 토큰: {}", token);
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth != null && auth.isAuthenticated()) {
            Object principal = auth.getPrincipal();
            log.info("principal = {}", principal);
        }

        return Map.of("token", token);
    }
}