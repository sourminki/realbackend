package com.example.security.feedback.repository;

import com.example.security.feedback.entity.FeedBackEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FeedRepository extends JpaRepository<FeedBackEntity, Long> {
    Optional<FeedBackEntity> findByNickname(String nickname);
}
