package com.project.userTest.Music;

import com.project.userTest.Exceptions.DuplicateResourceException;
import com.project.userTest.Exceptions.ResourceNotFoundException;
import com.project.userTest.Music.dto.MusicMapper;
import com.project.userTest.Music.dto.MusicRequest;
import com.project.userTest.Music.dto.MusicResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class MusicService {

    private final MusicRepository MusicRepository;

    // CREATE Music
    public MusicResponse createMusic(MusicRequest dto) {
        if (MusicRepository.existsByMusic_name(dto.getMusic_name())) {
            throw new DuplicateResourceException("name music", dto.getMusic_name());
        }
        Music Music = MusicMapper.toEntity(dto);
        Music savedMusic = MusicRepository.save(Music);
        return MusicMapper.toResponse(savedMusic);
    }

    // GET Music BY ID
    public MusicResponse getMusicById(UUID id) {
        Music Music = MusicRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Music não encontrado com ID: " + id));
        return MusicMapper.toResponse(Music);
    }

    // GET ALL MusicS - COMPLETO
    public List<MusicResponse> getAllMusics() {
        List<Music> Musics = MusicRepository.findAll();
        return Musics.stream()
                .map(MusicMapper::toResponse)
                .collect(Collectors.toList());
    }

    // DELETE Music
    public void deleteById(UUID id) {
        if (!MusicRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuário não encontrado com ID: " + id);
        }
        MusicRepository.deleteById(id);
    }

    public MusicResponse updateMusicById(UUID id, MusicRequest dto) {
        // Busca o usuário existente
        Music existingMusic = MusicRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com ID: " + id));

        // Atualiza apenas os campos permitidos
        existingMusic.setMusic_name(dto.getMusic_name());
        existingMusic.setMusic_album(dto.getMusic_album());
        existingMusic.setMusic_author(dto.getMusic_author());
        existingMusic.setMusic_type(dto.getMusic_type());
        existingMusic.setMusic_year(dto.getMusic_year());
        existingMusic.setUpdateAc(LocalDateTime.now()); // Atualiza a data

        // Salva as alterações
        Music updatedMusic = MusicRepository.save(existingMusic);

        // Retorna o response
        return MusicMapper.toResponse(updatedMusic);
    }
}