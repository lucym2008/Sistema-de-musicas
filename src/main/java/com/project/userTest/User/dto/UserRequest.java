package com.project.userTest.User.dto;

import com.project.userTest.Music.dto.MusicRequest;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class UserRequest {

    @NotBlank(message = "Nome é obrigatório")
    private String user_name;

    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email inválido")
    private String user_email;

    private List<MusicRequest> favoriteMusics = new ArrayList<>();  // ← MUDEI para MusicRequest
}