package com.project.userTest.Music.dto;

import com.project.userTest.Music.Music;
import java.time.LocalDateTime;

public class MusicMapper {

    public static Music toEntity(MusicRequest dto) {
        Music music = new Music();
        music.setMusic_name(dto.getMusic_name());
        music.setMusic_album(dto.getMusic_album());
        music.setMusic_author(dto.getMusic_author());
        music.setMusic_type(dto.getMusic_type());
        music.setMusic_year(dto.getMusic_year());
        music.setCreationAc(LocalDateTime.now());
        music.setUpdateAc(LocalDateTime.now());
        return music;
    }

    public static MusicResponse toResponse(Music music) {
        return MusicResponse.builder()
                .music_id(music.getMusic_id())
                .music_name(music.getMusic_name())
                .music_album(music.getMusic_album())
                .music_author(music.getMusic_author())
                .music_type(music.getMusic_type())
                .music_year(music.getMusic_year())
                .creationAc(music.getCreationAc())
                .updateAc(music.getUpdateAc())
                // ⚠️ NÃO TEM .usersWhoFavorited() AQUI!
                .build();
    }
}