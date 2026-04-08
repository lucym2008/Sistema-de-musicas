package com.project.userTest.User.dto;

import com.project.userTest.Music.Music;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class UserRequest {

    // USER REQUEST É A ENTRADA DO USUARIO

    @NotBlank(message = "Nome é obrigatório")
    private String user_name;

    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email inválido")
    private String user_email;

    private LocalDateTime creationAc = LocalDateTime.now();
    private List<Music> favoriteMusics = new ArrayList<>();

}