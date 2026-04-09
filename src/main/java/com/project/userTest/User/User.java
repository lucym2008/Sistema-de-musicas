package com.project.userTest.User;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.project.userTest.Music.Music;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tb_user")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID user_id;
    private String user_name;
    private String user_email;
    private LocalDateTime creationAc;
    private LocalDateTime updateAc;

    @JsonIgnore
    @ManyToMany
    @JoinTable(
            name = "user_favorite_musics",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "music_id")
    )
    private List<Music> favoriteMusics = new ArrayList<>();

    // Métodos úteis
    public void addFavoriteMusic(Music music) {
        if (!favoriteMusics.contains(music)) {
            favoriteMusics.add(music);
            music.getUsersWhoFavorited().add(this);
        }
    }

    public void removeFavoriteMusic(Music music) {
        favoriteMusics.remove(music);
        music.getUsersWhoFavorited().remove(this);
    }
}
