package com.figurinhas.figurinhasfutebol.service;

import java.util.List;

import com.figurinhas.figurinhasfutebol.dto.FigurinhaDTO;
import org.springframework.stereotype.Service;

import com.figurinhas.figurinhasfutebol.entity.Figurinha;
import com.figurinhas.figurinhasfutebol.repository.FigurinhaRepository;

import jakarta.annotation.PostConstruct;

@Service
public class FigurinhaService {

    private final FigurinhaRepository repository;

    public FigurinhaService(FigurinhaRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void init() {
        listarTodas().forEach(f -> System.out.println(">> " + f.getNomeJogador()));
    }

    public List<Figurinha> listarTodas() {
        return repository.findAll();
    }

    public List<Figurinha> listarPorIdSelecao(Long idSelecao) {
        return repository.findByIdSelecao(idSelecao);
    }

    public Figurinha saveRequisition(Figurinha figurinha) {
        return repository.save(figurinha);
    }

    public Figurinha atualizarFigurinha(Long id, Figurinha novaFigurinha) {
        return repository.findById(id).map(figurinhaExistente -> {
            figurinhaExistente.setNomeJogador(novaFigurinha.getNomeJogador());
            figurinhaExistente.setIdSelecao(novaFigurinha.getIdSelecao());
            figurinhaExistente.setNomeSelecao(novaFigurinha.getNomeSelecao());
            figurinhaExistente.setCodigo(novaFigurinha.getCodigo());
            figurinhaExistente.setItem(novaFigurinha.getItem());
            return repository.save(figurinhaExistente);
        }).orElseThrow(() -> new RuntimeException("Figurinha com ID " + id + " não encontrada."));
    }

    public Figurinha buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Figurinha não encontrada com ID " + id));
    }

    public Figurinha criar(FigurinhaDTO dto) {
        Figurinha f = new Figurinha();
        f.setNomeJogador(dto.getNomeJogador());
        f.setIdSelecao(dto.getIdSelecao());
        f.setNomeSelecao(dto.getNomeSelecao());
        f.setCodigo(dto.getCodigo());
        f.setItem(dto.getItem());
        return saveRequisition(f);
    }

    public Figurinha atualizar(Long id, FigurinhaDTO dto) {
        Figurinha f = new Figurinha();
        f.setNomeJogador(dto.getNomeJogador());
        f.setIdSelecao(dto.getIdSelecao());
        f.setNomeSelecao(dto.getNomeSelecao());
        f.setCodigo(dto.getCodigo());
        f.setItem(dto.getItem());
        return atualizarFigurinha(id, f);
    }

    public void deletarFigurinha(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Figurinha com ID " + id + " não encontrada.");
        }
        repository.deleteById(id);
    }

}
