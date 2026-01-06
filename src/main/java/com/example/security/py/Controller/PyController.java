package com.example.security.py.Controller;

import com.example.security.py.Service.PyService;
import com.example.security.py.dto.FrontDTO;
import com.example.security.py.dto.TendencyDTO;
import com.example.security.py.dto.response.AIScheduleResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/Timo/Py")
public class PyController { //피드백,

    private final PyService pyService;

    @PostMapping("/tendency")
    public ResponseEntity<?> tendency(@RequestBody TendencyDTO dto) {
        pyService.TendencySave(dto);
        //return ResponseEntity.ok().body(pyService.analyzeTendency(dto));
        return ResponseEntity.ok().build();
    }

    @PostMapping("/ai/recommend")
    public ResponseEntity<?> recommend(@RequestBody FrontDTO dto) {
        AIScheduleResponseDTO response = pyService.generateSchedule(dto);
        return ResponseEntity.ok().body(response);
    }
}