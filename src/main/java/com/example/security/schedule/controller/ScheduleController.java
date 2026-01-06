package com.example.security.schedule.controller;

import com.example.security.schedule.dto.ScheduleDTO;
import com.example.security.schedule.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/schedule")
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService scheduleService;

    @PostMapping("/add")
    public ResponseEntity<?> ScheduleAdd(@RequestBody ScheduleDTO dto) {
        scheduleService.AddSchedule(dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/load")
    public ResponseEntity<List<ScheduleDTO>> ScheduleLoad(@RequestParam String nickname, LocalDate date) {
        return ResponseEntity.ok().body(scheduleService.LoadSchedule(nickname, date));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> ScheduleDelete(@RequestBody ScheduleDTO dto) {
        scheduleService.scheduleDelete(dto);
        return ResponseEntity.ok().body("삭제 성공");
    }
}