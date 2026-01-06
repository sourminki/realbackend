package com.example.security.py.Service;

import com.example.security.feedback.entity.FeedBackEntity;
import com.example.security.feedback.repository.FeedRepository;
import com.example.security.py.Entity.TendencyEntity;
import com.example.security.py.dto.FixedTimeDTO;
import com.example.security.py.dto.FrontDTO;
import com.example.security.py.dto.TaskDTO;
import com.example.security.py.dto.TendencyDTO;
import com.example.security.py.dto.request.AIScheduleRequestDTO;
import com.example.security.py.dto.response.AIScheduleResponseDTO;
import com.example.security.py.repository.PyRepository;
import com.example.security.schedule.entity.ScheduleEntity;
import com.example.security.schedule.repository.ScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

import static com.example.security.py.dto.TendencyDTO.toTendencyDTO;

@Service
@RequiredArgsConstructor
public class PyService {

    private final PyRepository repository;

    private final WebClient.Builder webClientBuilder;

    private final ScheduleRepository scheduleRepository;

    private final FeedRepository feedRepository;

    @Value("${groq.api-key}")
    private String Apikey;

    public AIScheduleResponseDTO generateSchedule(FrontDTO dto) {
        TendencyEntity tendency = repository.findByNickname(dto.getNickname())
                .orElseThrow(() -> new IllegalArgumentException("성향 없음"));

        //List<ScheduleEntity> task = scheduleRepository.findAllByNickname(dto.getNickname());

        List<TaskDTO> task = dto.getTask();

        List<ScheduleEntity> fixed = scheduleRepository.findAllByNickname(dto.getNickname());

        String history = feedRepository
                .findByNickname(dto.getNickname())
                .map(FeedBackEntity::getDescription)
                .orElse("");

        AIScheduleRequestDTO aiReq = new AIScheduleRequestDTO();

        aiReq.setNickname(dto.getNickname());              // userId
        aiReq.setDate(dto.getDate().toString());
        aiReq.setTendency(toTendencyDTO(tendency));

        aiReq.setTask(task);

        aiReq.setFixed(
                fixed.stream()
                        .map(FixedTimeDTO::from)
                        .toList()
        );

        aiReq.setFeed(history);

        return generateSchedule(aiReq);
    }

    public void TendencySave(TendencyDTO dto) {
        TendencyEntity entity = new TendencyEntity();
        entity.setMorningNight(dto.getMorningNight());
        entity.setFocus(dto.getFocus());
        entity.setMaxFocus(dto.getMaxFocus());
        entity.setSleep(dto.getSleep());
        entity.setRising(dto.getRising());
        entity.setNickname(dto.getNickname());

        repository.save(entity);
    }
    /*public String getNgrokUrl() {
        try {
            return webClientBuilder.build()
                    .get()
                    .uri("http://localhost:4040/api/tunnels")
                    .retrieve()
                    .bodyToMono(JsonNode.class) // JSON 형태로 받기
                    .map(node -> node.get("tunnels").get(0).get("public_url").asText())
                    .block(); // 주소를 가져올 때까지 잠시 기다림 (동기적 처리)
        } catch (Exception e) {
            System.err.println("ngrok 주소 호출 실패: " + e.getMessage());
            return null;
        }
    }*/

    public AIScheduleResponseDTO generateSchedule(AIScheduleRequestDTO request) {

        //String ngrokUrl = getNgrokUrl();
        String ngrokUrl = "https://choosy-shawanda-barrenly.ngrok-free.dev";
        if (ngrokUrl == null) {
            throw new IllegalStateException("ngrok URL을 가져오지 못했습니다.");
        }

        WebClient aiWebClient = webClientBuilder
                .baseUrl(ngrokUrl)
                .build();

        return aiWebClient.post()
                .uri("/api/ai/generate-schedule")
                .header("X-API-Key", Apikey)
                .bodyValue(request)
                .retrieve()
                .bodyToMono(AIScheduleResponseDTO.class)
                .block();
    }
}
