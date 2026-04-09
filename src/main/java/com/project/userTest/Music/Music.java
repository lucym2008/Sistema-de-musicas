package com.project.userTest.Music;

import com.project.userTest.User.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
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

    @ManyToMany(mappedBy = "favoriteMusics")
    private List<User> usersWhoFavorited = new ArrayList<>();

    // Método para saber quantos favoritos
    public int getFavoriteCount() {
        return usersWhoFavorited.size();
    }

}
