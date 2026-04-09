package com.project.userTest.User.dto;

import com.project.userTest.Music.dto.MusicResponse;
import lombok.Builder;
import lombok.Getter;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Builder
public class UserResponse {

    private UUID user_id;
    private String user_name;
    private String user_email;
    private LocalDateTime creationAc;
    private LocalDateTime updateAc;
    private List<MusicResponse> favoriteMusics;  // ← OK, só música, sem usuários
}