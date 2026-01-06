package com.example.security.py.repository;

import com.example.security.py.Entity.TendencyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PyRepository extends JpaRepository<TendencyEntity, Long> {
    Optional<TendencyEntity> findByNickname(String nickname);
}
