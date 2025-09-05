package com.figurinhas.figurinhasfutebol.controller;

import com.figurinhas.figurinhasfutebol.dto.AlbumDTO;
import com.figurinhas.figurinhasfutebol.dto.AlbumResponseDTO;
import com.figurinhas.figurinhasfutebol.service.AlbumService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/albuns")
public class AlbumController {

    private final AlbumService service;

    public AlbumController(AlbumService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<AlbumResponseDTO>> listar() {
        List<AlbumResponseDTO> albuns = service.listar();
        return ResponseEntity.ok(albuns);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlbumResponseDTO> obter(@PathVariable Long id) {
        AlbumResponseDTO album = service.obter(id);
        return ResponseEntity.ok(album);
    }

    @PostMapping
    public ResponseEntity<AlbumResponseDTO> criar(@RequestBody @Valid AlbumDTO dto) {
        AlbumResponseDTO criado = service.criar(dto);
        return ResponseEntity.created(URI.create("/albuns/" + criado.getId())).body(criado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlbumResponseDTO> atualizar(@PathVariable Long id,
                                                      @RequestBody @Valid AlbumDTO dto) {
        AlbumResponseDTO atualizado = service.atualizar(id, dto);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        service.remover(id);
        return ResponseEntity.noContent().build();
    }
}
