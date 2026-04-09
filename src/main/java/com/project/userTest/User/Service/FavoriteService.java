package com.project.userTest.User.Service;

import com.project.userTest.Exceptions.ResourceNotFoundException;
import com.project.userTest.Music.Music;
import com.project.userTest.Music.MusicRepository;
import com.project.userTest.Music.dto.MusicResponse;
import com.project.userTest.User.User;
import com.project.userTest.User.UserRepository;
import com.project.userTest.User.dto.UserMapper;
import com.project.userTest.User.dto.UserResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FavoriteService {

    private final UserRepository userRepository;
    private final MusicRepository musicRepository;

    @Transactional
    public UserResponse addFavorite(UUID userId, UUID musicId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: " + userId));

        Music music = musicRepository.findById(musicId)
                .orElseThrow(() -> new ResourceNotFoundException("Música não encontrada: " + musicId));

        user.addFavoriteMusic(music);
        user = userRepository.save(user);

        return UserMapper.toResponse(user);
    }

    @Transactional
    public UserResponse removeFavorite(UUID userId, UUID musicId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: " + userId));

        Music music = musicRepository.findById(musicId)
                .orElseThrow(() -> new ResourceNotFoundException("Música não encontrada: " + musicId));

        user.removeFavoriteMusic(music);
        user = userRepository.save(user);

        return UserMapper.toResponse(user);
    }

    @Transactional(readOnly = true)
    public List<MusicResponse> getUserFavorites(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: " + userId));

        return user.getFavoriteMusics().stream()
                .map(music -> MusicResponse.builder()
                        .music_id(music.getMusic_id())
                        .music_name(music.getMusic_name())
                        .music_album(music.getMusic_album())
                        .music_author(music.getMusic_author())
                        .music_type(music.getMusic_type())
                        .music_year(music.getMusic_year())
                        .creationAc(music.getCreationAc())
                        .updateAc(music.getUpdateAc())
                        .build())
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<MusicResponse> getMostFavorited() {
        return musicRepository.findAll().stream()
                .sorted((m1, m2) -> Integer.compare(m2.getFavoriteCount(), m1.getFavoriteCount()))
                .limit(10)
                .map(music -> MusicResponse.builder()
                        .music_id(music.getMusic_id())
                        .music_name(music.getMusic_name())
                        .music_album(music.getMusic_album())
                        .music_author(music.getMusic_author())
                        .music_type(music.getMusic_type())
                        .music_year(music.getMusic_year())
                        .creationAc(music.getCreationAc())
                        .updateAc(music.getUpdateAc())
                        // ⚠️ REMOVIDO .usersWhoFavorited(null) ⚠️
                        .build())
                .collect(Collectors.toList());
    }
}