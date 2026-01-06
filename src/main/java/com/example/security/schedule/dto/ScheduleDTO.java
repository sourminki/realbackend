package com.example.security.schedule.dto;

import com.example.security.schedule.entity.ScheduleEntity;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
public class ScheduleDTO {
    private String nickname;

    private LocalDate date;

    private String time;

    private String title;

    private String endTime;

    public ScheduleDTO(ScheduleEntity entity) {
        this.nickname = entity.getNickname();
        this.date = entity.getDate();
        this.time = entity.getTime();
        this.title = entity.getTitle();
        this.endTime = entity.getEndTime();
    }
}
