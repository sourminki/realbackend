package com.example.security.py.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ScheduleItemDTO {
    private String time;

    private String endTime;

    private String title;
}
