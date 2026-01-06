package com.example.security.py.dto;

import com.example.security.schedule.entity.ScheduleEntity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskDTO {
    private String title;

    //private String endTime;

    public static TaskDTO from(ScheduleEntity entity) {
        TaskDTO dto = new TaskDTO();
        dto.setTitle(entity.getTitle());
        //dto.setEndTime(entity.getEndTime());

        return dto;
    }
}