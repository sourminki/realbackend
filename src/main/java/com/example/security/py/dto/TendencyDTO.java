package com.example.security.py.dto;

import com.example.security.py.Entity.TendencyEntity;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TendencyDTO {
    private String nickname;

    private String morningNight;

    private int focus;

    private int maxFocus;

    private String sleep;

    private String rising;

    /*public static TendencyDTO from(TendencyEntity entity) {
        return TendencyDTO.builder()
                .morningNight(entity.getMorningNight())
                .focus(entity.getFocus())
                .maxFocus(entity.getMaxFocus())
                .sleep(entity.getSleep())
                .rising(entity.getRising())
                .build();
    }*/

    public static TendencyDTO toTendencyDTO(TendencyEntity entity) {
        TendencyDTO dto = new TendencyDTO();
        dto.setMorningNight(entity.getMorningNight());
        dto.setFocus(entity.getFocus());
        dto.setMaxFocus(entity.getMaxFocus());
        dto.setSleep(entity.getSleep());
        dto.setRising(entity.getRising());
        return dto;
    }
}
