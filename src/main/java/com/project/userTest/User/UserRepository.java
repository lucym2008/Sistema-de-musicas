package com.project.userTest.User;

import com.project.userTest.Music.Music;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    // Buscar favoritos de um usuário
    @Query("SELECT u.favoriteMusics FROM User u WHERE u.id = :userId")
    List<Music> findFavoriteMusicsByUserId(@Param("userId") UUID userId);

    // Buscar usuário por email (USANDO @Query explícita)
    @Query("SELECT u FROM User u WHERE u.user_email = :email")
    Optional<User> findByUser_email(@Param("email") String email);

    // Verificar se email existe (USANDO @Query explícita)
    @Query("SELECT CASE WHEN COUNT(u) > 0 THEN true ELSE false END FROM User u WHERE u.user_email = :email")
    boolean existsByUser_email(@Param("email") String email);
}