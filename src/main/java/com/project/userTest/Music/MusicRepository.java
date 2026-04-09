package com.project.userTest.Music;

import com.project.userTest.User.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MusicRepository extends JpaRepository<Music, UUID> {

    // Buscar músicas mais favoritadas
    @Query("SELECT m FROM Music m ORDER BY SIZE(m.usersWhoFavorited) DESC")
    List<Music> findMostFavorited();

    // Verificar se existe música com esse nome (USANDO @Query explícita)
    @Query("SELECT CASE WHEN COUNT(m) > 0 THEN true ELSE false END FROM Music m WHERE m.music_name = :musicName")
    boolean existsByMusic_name(@Param("musicName") String musicName);

    // Buscar música por nome (opcional)
    @Query("SELECT m FROM Music m WHERE m.music_name = :musicName")
    Optional<Music> findByMusic_name(@Param("musicName") String musicName);
}