package com.figurinhas.figurinhasfutebol.controller;

import com.figurinhas.figurinhasfutebol.dto.FigurinhaDTO;
import com.figurinhas.figurinhasfutebol.entity.Figurinha;
import com.figurinhas.figurinhasfutebol.service.FigurinhaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Valid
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
    public List<Figurinha> listarPorSelecao(@PathVariable Long idSelecao) {
        return service.listarPorIdSelecao(idSelecao);
    }

    // Controller
    @PostMapping("/cadastrar")
    public ResponseEntity<Figurinha> cadastrarFigurinha(@RequestBody @Valid FigurinhaDTO dto) {
        Figurinha salvo = service.criar(dto);
        return ResponseEntity.ok(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Figurinha> atualizarFigurinha(@PathVariable Long id,
                                               @RequestBody @Valid FigurinhaDTO dto) {
        Figurinha atualizado = service.atualizar(id, dto);
        return ResponseEntity.ok(atualizado);
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarFigurinha(@PathVariable Long id) {
        service.deletarFigurinha(id);
        return ResponseEntity.noContent().build();
    }

}

