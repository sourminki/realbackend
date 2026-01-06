package com.example.security.email.service;

import com.example.security.email.entity.EmailEntity;
import com.example.security.email.repository.EmailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    private final EmailRepository repository;

    public void sendAuthMail(String email) {
        String code = createCode();

        EmailEntity auth = repository.findByEmail(email)
                .orElse(new EmailEntity());

        auth.setEmail(email);
        auth.setAuthCode(code);
        auth.setVerified(false);
        auth.setExpireAt(LocalDateTime.now().plusMinutes(5));

        repository.save(auth);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("[인증] 이메일 인증 코드");
        message.setText("인증 코드는 [" + code + "] 입니다.");

        mailSender.send(message);
    }

    private String createCode() {
        return String.valueOf((int)(Math.random() * 900000) + 100000);
    }

    public void verifyEmail(String email, String code) {
        EmailEntity auth = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("인증 요청 없음"));

        if (auth.isVerified()) {
            throw new RuntimeException("이미 인증됨");
        }

        if (auth.getExpireAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("인증 코드 만료");
        }

        if (!auth.getAuthCode().equals(code)) {
            throw new RuntimeException("인증 코드 불일치");
        }

        auth.setVerified(true);
        repository.save(auth);
    }
}
