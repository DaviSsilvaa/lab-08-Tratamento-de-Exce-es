package com.figurinhas.figurinhasfutebol.service;

import com.figurinhas.figurinhasfutebol.dto.AlbumDTO;
import com.figurinhas.figurinhasfutebol.dto.AlbumResponseDTO;
import com.figurinhas.figurinhasfutebol.model.Album;
import com.figurinhas.figurinhasfutebol.repository.AlbumRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AlbumService {

    private final AlbumRepository repo;

    public AlbumService(AlbumRepository repo) {
        this.repo = repo;
    }

    private AlbumResponseDTO toResponseDTO(Album album) {
        AlbumResponseDTO dto = new AlbumResponseDTO();
        dto.setId(album.getId());
        dto.setTitulo(album.getTitulo());
        return dto;
    }

    private Album toEntity(AlbumDTO dto) {
        Album album = new Album();
        album.setTitulo(dto.getTitulo());
        return album;
    }

    public List<AlbumResponseDTO> listar() {
        List<Album> albuns = repo.findAll();
        return albuns.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public AlbumResponseDTO obter(Long id) {
        Album album = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Álbum não encontrado: " + id));
        return toResponseDTO(album);
    }

    public AlbumResponseDTO criar(AlbumDTO dto) {
        Album album = toEntity(dto);
        Album salvo = repo.save(album);
        return toResponseDTO(salvo);
    }

    public AlbumResponseDTO atualizar(Long id, AlbumDTO dto) {
        Album existente = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Álbum não encontrado: " + id));
        existente.setTitulo(dto.getTitulo());
        Album atualizado = repo.save(existente);
        return toResponseDTO(atualizado);
    }

    public void remover(Long id) {
        repo.deleteById(id);
    }
}
