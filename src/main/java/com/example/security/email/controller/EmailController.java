package com.example.security.email.controller;

import com.example.security.email.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/Timo/auth/email")
public class EmailController {

    private final EmailService service;

    @PostMapping("/send")
    public ResponseEntity<?> send(@RequestParam String email) {
        log.info("email: {}", email);
        service.sendAuthMail(email);
        return ResponseEntity.ok().body("성공");
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verify(@RequestParam String email, @RequestParam String code) {
        service.verifyEmail(email, code);
        return ResponseEntity.ok().body("성공");
    }
}
