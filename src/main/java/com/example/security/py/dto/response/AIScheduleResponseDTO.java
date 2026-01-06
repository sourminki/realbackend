package com.example.security.py.dto.response;

import com.example.security.py.dto.ScheduleItemDTO;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@Getter
@Setter
public class AIScheduleResponseDTO {
    private List<ScheduleItemDTO> schedules;

    private String recommend;
}