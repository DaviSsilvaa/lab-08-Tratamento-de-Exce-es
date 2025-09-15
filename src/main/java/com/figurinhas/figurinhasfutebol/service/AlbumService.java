package com.figurinhas.figurinhasfutebol.service;

import com.figurinhas.figurinhasfutebol.dto.AlbumDTO;
import com.figurinhas.figurinhasfutebol.dto.AlbumResponseDTO;
import com.figurinhas.figurinhasfutebol.exception.BadRequestException;
import com.figurinhas.figurinhasfutebol.exception.OperationNotAllowedException;
import com.figurinhas.figurinhasfutebol.exception.ResourceNotFoundException;
import com.figurinhas.figurinhasfutebol.model.Album;
import com.figurinhas.figurinhasfutebol.repository.AlbumRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@Transactional
public class AlbumService {

    private final AlbumRepository repo;

    public AlbumService(AlbumRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public List<AlbumResponseDTO> listar() {
        return repo.findAll().stream().map(this::toResponseDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public AlbumResponseDTO obter(Long id) {
        if (id == null) throw new BadRequestException("ID do álbum é obrigatório.");
        Album album = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Álbum não encontrado: " + id));
        return toResponseDTO(album);
    }

    public AlbumResponseDTO criar(AlbumDTO dto) {
        validar(dto);
        Album salvo = repo.save(toEntity(dto));
        return toResponseDTO(salvo);
    }

    public AlbumResponseDTO atualizar(Long id, AlbumDTO dto) {
        if (id == null) throw new BadRequestException("ID do álbum é obrigatório.");
        validar(dto);
        Album existente = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Álbum não encontrado: " + id));
        existente.setTitulo(dto.getTitulo());
        return toResponseDTO(repo.save(existente));
    }

    public void remover(Long id) {
        if (id == null) throw new BadRequestException("ID do álbum é obrigatório.");
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Álbum não encontrado: " + id);
        }
        try {
            repo.deleteById(id);
        } catch (DataIntegrityViolationException ex) {
            throw new OperationNotAllowedException("Não é possível remover o álbum " + id + " pois há vínculos relacionados.");
        }
    }

    private void validar(AlbumDTO dto) {
        Objects.requireNonNull(dto, "Payload do álbum é obrigatório.");
        if (dto.getTitulo() == null || dto.getTitulo().isBlank()) {
            throw new BadRequestException("Título do álbum é obrigatório.");
        }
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
}
