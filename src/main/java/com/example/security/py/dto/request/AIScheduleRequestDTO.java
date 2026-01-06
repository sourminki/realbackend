package com.example.security.py.dto.request;

import com.example.security.py.dto.FixedTimeDTO;
import com.example.security.py.dto.TaskDTO;
import com.example.security.py.dto.TendencyDTO;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AIScheduleRequestDTO {
    private String nickname;

    private String date;

    private TendencyDTO tendency;

    private List<TaskDTO> task;

    private List<FixedTimeDTO> fixed;

    private String feed;
}
