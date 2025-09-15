package com.figurinhas.figurinhasfutebol.controller;

import com.figurinhas.figurinhasfutebol.dto.AlbumDTO;
import com.figurinhas.figurinhasfutebol.dto.AlbumResponseDTO;
import com.figurinhas.figurinhasfutebol.service.AlbumService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@Validated
@RestController
@RequestMapping("/albuns")
public class AlbumController {

    private final AlbumService service;

    public AlbumController(AlbumService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<AlbumResponseDTO>> listar(
            @RequestParam(defaultValue = "0") @Min(value = 0, message = "Página não pode ser negativa") int page,
            @RequestParam(defaultValue = "10") @Min(value = 1, message = "Tamanho da página deve ser no mínimo 1") int size) {
        List<AlbumResponseDTO> albuns = service.listar();
        return ResponseEntity.ok(albuns);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlbumResponseDTO> obter(@PathVariable @Min(value = 1, message = "ID deve ser maior que 0") Long id) {
        AlbumResponseDTO album = service.obter(id);
        return ResponseEntity.ok(album);
    }

    @PostMapping
    public ResponseEntity<AlbumResponseDTO> criar(@RequestBody @Valid AlbumDTO dto) {
        AlbumResponseDTO criado = service.criar(dto);
        return ResponseEntity.created(URI.create("/albuns/" + criado.getId())).body(criado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlbumResponseDTO> atualizar(@PathVariable @Min(value = 1, message = "ID deve ser maior que 0") Long id,
                                                      @RequestBody @Valid AlbumDTO dto) {
        AlbumResponseDTO atualizado = service.atualizar(id, dto);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable @Min(value = 1, message = "ID deve ser maior que 0") Long id) {
        service.remover(id);
        return ResponseEntity.noContent().build();
    }
}
