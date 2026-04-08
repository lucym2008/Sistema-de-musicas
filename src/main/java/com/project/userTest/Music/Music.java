package com.project.userTest.Music;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_music")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Music {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID music_id;
    private String music_name;
    private String music_album;
    private String music_author;
    private String music_type;
    private String music_year;
    private LocalDateTime creationAc;
    private LocalDateTime updateAc;



}
