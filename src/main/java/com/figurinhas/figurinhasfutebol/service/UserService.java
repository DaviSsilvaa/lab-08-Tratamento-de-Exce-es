package com.figurinhas.figurinhasfutebol.service;

import com.figurinhas.figurinhasfutebol.dto.UserDTO;
import com.figurinhas.figurinhasfutebol.dto.UserResponseDTO;
import com.figurinhas.figurinhasfutebol.entity.User;
import com.figurinhas.figurinhasfutebol.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public List<UserResponseDTO> listar() {
        return repo.findAll().stream().map(this::toResponseDTO).collect(Collectors.toList());
    }

    public UserResponseDTO obter(Long id) {
        User user = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado: " + id));
        return toResponseDTO(user);
    }

    public UserResponseDTO criar(UserDTO dto) {
        if (repo.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Já existe um usuário com o e-mail: " + dto.getEmail());
        }

        User user = new User();
        user.setNome(dto.getNome());
        user.setEmail(dto.getEmail());

        User salvo = repo.save(user);
        return toResponseDTO(salvo);
    }


    public UserResponseDTO atualizar(Long id, UserDTO dto) {
        User user = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado: " + id));

        user.setNome(dto.getNome());
        user.setEmail(dto.getEmail());

        User atualizado = repo.save(user);
        return toResponseDTO(atualizado);
    }

    public void remover(Long id) {
        repo.deleteById(id);
    }

    private UserResponseDTO toResponseDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setNome(user.getNome());
        dto.setEmail(user.getEmail());
        return dto;
    }
}
