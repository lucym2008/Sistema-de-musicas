package com.project.userTest.Music.dto;

import lombok.Builder;
import lombok.Getter;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
public class MusicResponse {

    private UUID music_id;
    private String music_name;
    private String music_album;
    private String music_author;
    private String music_type;
    private String music_year;
    private LocalDateTime creationAc;
    private LocalDateTime updateAc;
    // SEM usersWhoFavorited!
}