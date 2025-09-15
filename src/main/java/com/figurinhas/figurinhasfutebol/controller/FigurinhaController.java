package com.figurinhas.figurinhasfutebol.controller;

import com.figurinhas.figurinhasfutebol.dto.FigurinhaDTO;
import com.figurinhas.figurinhasfutebol.entity.Figurinha;
import com.figurinhas.figurinhasfutebol.service.FigurinhaService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequestMapping("/figurinhas/selecao")
public class FigurinhaController {

    private final FigurinhaService service;

    public FigurinhaController(FigurinhaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Figurinha> listarTodas() {
        return service.listarTodas();
    }

    @GetMapping("/{idSelecao}")
    public List<Figurinha> listarPorSelecao(
            @PathVariable @Min(value = 1, message = "idSelecao deve ser maior que 0") Long idSelecao) {
        return service.listarPorIdSelecao(idSelecao);
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<Figurinha> cadastrarFigurinha(@RequestBody @Valid FigurinhaDTO dto) {
        Figurinha salvo = service.criar(dto);
        return ResponseEntity.ok(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Figurinha> atualizarFigurinha(
            @PathVariable @Min(value = 1, message = "ID deve ser maior que 0") Long id,
            @RequestBody @Valid FigurinhaDTO dto) {
        Figurinha atualizado = service.atualizar(id, dto);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarFigurinha(
            @PathVariable @Min(value = 1, message = "ID deve ser maior que 0") Long id) {
        service.deletarFigurinha(id);
        return ResponseEntity.noContent().build();
    }
}
