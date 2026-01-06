package com.example.security.feedback.service;

import com.example.security.feedback.dto.FeedBackDTO;
import com.example.security.feedback.entity.FeedBackEntity;
import com.example.security.feedback.repository.FeedRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FeedService {
    private final FeedRepository repository;

    public void FeedBackSave(FeedBackDTO dto) {
        FeedBackEntity entity = new FeedBackEntity();

        entity.setNickname(dto.getNickname());

        entity.setDescription(dto.getDescription());

        repository.save(entity);
    }
}