package com.example.security.schedule.repository;

import com.example.security.schedule.entity.ScheduleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ScheduleRepository extends JpaRepository<ScheduleEntity, Long> {
    List<ScheduleEntity> findAllByDateAndNickname(LocalDate date, String nickname);
    List<ScheduleEntity> findAllByNickname(String nickname);
    List<ScheduleEntity> findByNotifiedFalse();
    Optional<ScheduleEntity> deleteByDateAndNickname(LocalDate date, String nickname);
}
