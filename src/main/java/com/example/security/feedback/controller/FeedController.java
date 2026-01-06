package com.example.security.feedback.controller;

import com.example.security.feedback.dto.FeedBackDTO;
import com.example.security.feedback.service.FeedService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class FeedController {

    private final FeedService service;

    @PostMapping("/Timo/Py/FeedBack")
    public ResponseEntity<?> feedBack(@RequestBody FeedBackDTO dto) {
        service.FeedBackSave(dto);
        return ResponseEntity.ok().build();
    }
}
