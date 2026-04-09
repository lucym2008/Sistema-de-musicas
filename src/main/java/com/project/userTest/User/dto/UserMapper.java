package com.project.userTest.User.dto;

import com.project.userTest.Music.dto.MusicMapper;
import com.project.userTest.Music.dto.MusicResponse;
import com.project.userTest.User.User;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class UserMapper {

    // Request → Entity
    public static User toEntity(UserRequest dto) {
        User user = new User();
        user.setUser_name(dto.getUser_name());
        user.setUser_email(dto.getUser_email());
        user.setCreationAc(LocalDateTime.now());
        user.setUpdateAc(LocalDateTime.now());

        // Converte os MusicRequest para Music
        if (dto.getFavoriteMusics() != null && !dto.getFavoriteMusics().isEmpty()) {
            user.setFavoriteMusics(
                    dto.getFavoriteMusics().stream()
                            .map(MusicMapper::toEntity)
                            .collect(Collectors.toList())
            );
        }

        return user;
    }

    // Entity → Response
    public static UserResponse toResponse(User user) {
        List<MusicResponse> favoriteMusics = null;

        if (user.getFavoriteMusics() != null && !user.getFavoriteMusics().isEmpty()) {
            favoriteMusics = user.getFavoriteMusics().stream()
                    .map(MusicMapper::toResponse)
                    .collect(Collectors.toList());
        }

        return UserResponse.builder()
                .user_id(user.getUser_id())
                .user_name(user.getUser_name())
                .user_email(user.getUser_email())
                .creationAc(user.getCreationAc())
                .updateAc(user.getUpdateAc())
                .favoriteMusics(favoriteMusics)
                .build();
    }
}