package com.example.security.py.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class FrontDTO {
    private String nickname;

    private LocalDate date;

    List<TaskDTO> task;
}
