package com.project.userTest.Music.dto;

import com.project.userTest.User.dto.UserRequest;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class MusicRequest {

    @NotBlank(message = "Nome da música é obrigatório")
    private String music_name;

    @NotBlank(message = "Álbum é obrigatório")
    private String music_album;

    @NotBlank(message = "Autor é obrigatório")
    private String music_author;

    @NotBlank(message = "Tipo/Gênero é obrigatório")
    private String music_type;

    @NotBlank(message = "Ano é obrigatório")
    private String music_year;

    private List<UserRequest> usersWhoFavorited = new ArrayList<>();  // ← MUDEI para UserRequest
}