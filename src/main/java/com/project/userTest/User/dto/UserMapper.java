package com.project.userTest.User.dto;

import com.project.userTest.User.User;

import java.time.LocalDateTime;

public class UserMapper {

    // Request → Entity -- USUARIO VEM DO HTTP E VIRA CLASSE
    public static User toEntity(UserRequest dto) {
        User user = new User();
        user.setUser_name(dto.getUser_name());
        user.setUser_email(dto.getUser_email());
        user.setCreationAc(LocalDateTime.now());
        user.setUpdateAc(LocalDateTime.now());
        return user;
    }

    // Entity → Response -- USUARIO É RETORNADO AO HTTP COM RESPONSE(SEGURANÇA MELHOR)
    public static UserResponse toResponse(User user) {
        return UserResponse.builder()
                .user_id(user.getUser_id())
                .user_name(user.getUser_name())
                .user_email(user.getUser_email())
                .creationAc(user.getCreationAc())
                .updateAc(user.getUpdateAc())
                .build();
    }
}