package com.figurinhas.figurinhasfutebol.controller;

import com.figurinhas.figurinhasfutebol.dto.UserDTO;
import com.figurinhas.figurinhasfutebol.dto.UserResponseDTO;
import com.figurinhas.figurinhasfutebol.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequestMapping("/usuarios")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> criarUsuario(@RequestBody @Valid UserDTO dto) {
        UserResponseDTO response = userService.criar(dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> listarUsuarios() {
        return ResponseEntity.ok(userService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> obterUsuario(
            @PathVariable @Min(value = 1, message = "ID deve ser maior que 0") Long id) {
        return ResponseEntity.ok(userService.obter(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> atualizarUsuario(
            @PathVariable @Min(value = 1, message = "ID deve ser maior que 0") Long id,
            @RequestBody @Valid UserDTO dto) {
        return ResponseEntity.ok(userService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuario(
            @PathVariable @Min(value = 1, message = "ID deve ser maior que 0") Long id) {
        userService.remover(id);
        return ResponseEntity.noContent().build();
    }
}
