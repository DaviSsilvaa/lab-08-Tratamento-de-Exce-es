package com.figurinhas.figurinhasfutebol.service;

import com.figurinhas.figurinhasfutebol.dto.UserDTO;
import com.figurinhas.figurinhasfutebol.dto.UserResponseDTO;
import com.figurinhas.figurinhasfutebol.entity.User;
import com.figurinhas.figurinhasfutebol.exception.BadRequestException;
import com.figurinhas.figurinhasfutebol.exception.ConflictException;
import com.figurinhas.figurinhasfutebol.exception.OperationNotAllowedException;
import com.figurinhas.figurinhasfutebol.exception.ResourceNotFoundException;
import com.figurinhas.figurinhasfutebol.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public List<UserResponseDTO> listar() {
        return repo.findAll().stream().map(this::toResponseDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public UserResponseDTO obter(Long id) {
        if (id == null) throw new BadRequestException("ID do usuário é obrigatório.");
        User user = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: " + id));
        return toResponseDTO(user);
    }

    public UserResponseDTO criar(UserDTO dto) {
        validar(dto);
        if (repo.existsByEmail(dto.getEmail())) {
            throw new ConflictException("Já existe um usuário com o e-mail: " + dto.getEmail());
        }
        User user = new User();
        user.setNome(dto.getNome());
        user.setEmail(dto.getEmail());
        return toResponseDTO(repo.save(user));
    }

    public UserResponseDTO atualizar(Long id, UserDTO dto) {
        if (id == null) throw new BadRequestException("ID do usuário é obrigatório.");
        validar(dto);

        User user = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: " + id));
        if (repo.existsByEmail(dto.getEmail()) && !dto.getEmail().equalsIgnoreCase(user.getEmail())) {
            throw new ConflictException("E-mail já está em uso: " + dto.getEmail());
        }

        user.setNome(dto.getNome());
        user.setEmail(dto.getEmail());
        return toResponseDTO(repo.save(user));
    }

    public void remover(Long id) {
        if (id == null) throw new BadRequestException("ID do usuário é obrigatório.");
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Usuário não encontrado: " + id);
        }
        try {
            repo.deleteById(id);
        } catch (DataIntegrityViolationException ex) {
            throw new OperationNotAllowedException("Não é possível remover o usuário " + id + " pois há vínculos relacionados.");
        }
    }

    private void validar(UserDTO dto) {
        Objects.requireNonNull(dto, "Payload do usuário é obrigatório.");
        if (dto.getNome() == null || dto.getNome().isBlank())
            throw new BadRequestException("Nome do usuário é obrigatório.");
        if (dto.getEmail() == null || dto.getEmail().isBlank())
            throw new BadRequestException("E-mail é obrigatório.");
    }

    private UserResponseDTO toResponseDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setNome(user.getNome());
        dto.setEmail(user.getEmail());
        return dto;
    }
}
