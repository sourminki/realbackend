package com.example.security.feedback.dto;

import com.example.security.feedback.entity.FeedBackEntity;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class FeedBackDTO {
    private String description;

    private String nickname;

    private FeedBackDTO from(FeedBackEntity entity) {
        FeedBackDTO dto = new FeedBackDTO();
        dto.setDescription(entity.getDescription());
        dto.setNickname(entity.getNickname());

        return dto;
    }
}
