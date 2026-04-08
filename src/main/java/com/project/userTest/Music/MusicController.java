package com.project.userTest.Music;

import com.project.userTest.Music.dto.MusicRequest;
import com.project.userTest.Music.dto.MusicResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/music")  // ← MUDEI PARA /Musics (sem v1/)
@AllArgsConstructor
public class MusicController {

    private final MusicService MusicService;

    @PostMapping
    public ResponseEntity<MusicResponse> createMusic(@RequestBody MusicRequest request) {
        var Music = MusicService.createMusic(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(Music);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MusicResponse> getMusicById(@PathVariable String id) {
        MusicResponse Music = MusicService.getMusicById(UUID.fromString(id));
        return ResponseEntity.ok(Music);
    }

    @GetMapping
    public ResponseEntity<List<MusicResponse>> getAllMusics() {
        List<MusicResponse> listMusics = MusicService.getAllMusics();
        return ResponseEntity.ok(listMusics);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable String id) {
        MusicService.deleteById(UUID.fromString(id));
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<MusicResponse> updateMusic(@PathVariable String id, @RequestBody MusicRequest request) {
        MusicResponse updatedMusic = MusicService.updateMusicById(UUID.fromString(id), request);
        return ResponseEntity.ok(updatedMusic); // ← Aqui está o que faltava!
    }
}