package com.example.security.schedule.service;

import com.example.security.schedule.dto.ScheduleDTO;
import com.example.security.schedule.entity.ScheduleEntity;
import com.example.security.schedule.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class ScheduleService {

    private final ScheduleRepository repository;

    private final SimpMessagingTemplate messagingTemplate;

    public void AddSchedule(ScheduleDTO dto) {
        ScheduleEntity entity = new ScheduleEntity();
        entity.setDate(dto.getDate());
        entity.setTime(dto.getTime());
        entity.setTitle(dto.getTitle());
        entity.setNickname(dto.getNickname());
        entity.setEndTime(dto.getEndTime());
        System.out.println(dto.getEndTime());

        repository.save(entity);
    }

    public List<ScheduleDTO> LoadSchedule(String nickname, LocalDate date) { //여기에 닉네임도 필요
        /*List<ScheduleDTO> load = repository.findAllByDate(dto.getDate())
                .stream()
                .map(ScheduleDTO::new)
                .toList();*/
        log.info("LoadSchedule {}", repository.findAllByDateAndNickname(date, nickname)
                .stream()
                .map(ScheduleDTO::new)
                .toList());
        return repository.findAllByDateAndNickname(date, nickname)
                .stream()
                .map(ScheduleDTO::new)
                .toList();

        /*log.info("일정 불러오기 {}", load);
        log.info("dto 닉네임 {}", dto.getNickname());

        return load;*/
    }

    public void scheduleDelete(ScheduleDTO dto) {
        repository.deleteByDateAndNickname(dto.getDate(), dto.getNickname());
    }

    @Scheduled(cron = "0 * * * * *")  // 매분 0초에 실행
    public void checkSchedules() {
        log.info("⏰ 스케줄러 실행됨: {}", LocalDateTime.now());
        LocalDateTime now = LocalDateTime.now().withSecond(0).withNano(0);
        List<ScheduleEntity> dueSchedules = repository.findByNotifiedFalse();

        for (ScheduleEntity schedule : dueSchedules) {
            try {
                LocalTime time = LocalTime.parse(schedule.getTime());
                LocalDate date = schedule.getDate();
                LocalDateTime scheduleTime = LocalDateTime.of(date, time);
                if(scheduleTime.equals(now)) {
                    String message = "🔔 지금 '" + schedule.getTitle() + "' 일정 시간이에요! 💪";

                    if (messagingTemplate != null) {
                        messagingTemplate.convertAndSend("/topic/notification/" + schedule.getNickname(), message);
                        log.info("✅ 알림 전송 성공: {}", message);
                        messagingTemplate.convertAndSend(
                                "/topic/notification",
                                "지금은 계획된 일정 시간입니다!"
                        );
                    } else {
                        log.info("❌ messagingTemplate이 null입니다!!!");
                    }
                    // 선택: 알림 보낸 일정은 상태 업데이트 (이미 알림 보냈다고 표시)
                    schedule.setNotified(true);
                    repository.save(schedule);
                }
            } catch (Exception e) {
                log.info("❌ 날짜 파싱 실패: ");
            }
        }
    }
}