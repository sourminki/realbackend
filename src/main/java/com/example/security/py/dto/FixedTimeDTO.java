package com.example.security.py.dto;

import com.example.security.schedule.entity.ScheduleEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FixedTimeDTO {
    private String time;

    private String endTime;

    private String title;

    public static FixedTimeDTO from(ScheduleEntity entity) {
        FixedTimeDTO dto = new FixedTimeDTO();
        dto.setTime(entity.getTime());
        dto.setEndTime(entity.getEndTime()); //타임 테이큰이 엔드 타임
        dto.setTitle(entity.getTitle());
        return dto;
    }
}
