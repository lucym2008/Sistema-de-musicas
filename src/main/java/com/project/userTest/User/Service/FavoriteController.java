package com.project.userTest.User.Service;


import com.project.userTest.User.Service.dto.FavoriteMusicDTO;
import com.project.userTest.Music.dto.MusicResponse;
import com.project.userTest.User.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    @PostMapping("/add")
    public ResponseEntity<UserResponse> addFavorite(@RequestBody FavoriteMusicDTO dto) {
        UserResponse user = favoriteService.addFavorite(dto.userId(), dto.musicId());
        return ResponseEntity.ok(user);
    }

    @PostMapping("/remove")
    public ResponseEntity<UserResponse> removeFavorite(@RequestBody FavoriteMusicDTO dto) {
        UserResponse user = favoriteService.removeFavorite(dto.userId(), dto.musicId());
        return ResponseEntity.ok(user);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<MusicResponse>> getUserFavorites(@PathVariable UUID userId) {
        List<MusicResponse> favorites = favoriteService.getUserFavorites(userId);
        return ResponseEntity.ok(favorites);
    }

    @GetMapping("/most-favorited")
    public ResponseEntity<List<MusicResponse>> getMostFavorited() {
        List<MusicResponse> mostFavorited = favoriteService.getMostFavorited();
        return ResponseEntity.ok(mostFavorited);
    }
}