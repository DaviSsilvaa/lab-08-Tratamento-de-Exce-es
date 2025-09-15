package com.figurinhas.figurinhasfutebol.service;

import com.figurinhas.figurinhasfutebol.dto.FigurinhaDTO;
import com.figurinhas.figurinhasfutebol.entity.Figurinha;
import com.figurinhas.figurinhasfutebol.exception.BadRequestException;
import com.figurinhas.figurinhasfutebol.exception.OperationNotAllowedException;
import com.figurinhas.figurinhasfutebol.exception.ResourceNotFoundException;
import com.figurinhas.figurinhasfutebol.repository.FigurinhaRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@Transactional
public class FigurinhaService {

    private final FigurinhaRepository repository;

    public FigurinhaService(FigurinhaRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void init() {
        listarTodas().forEach(f -> System.out.println(">> " + f.getNomeJogador()));
    }

    @Transactional(readOnly = true)
    public List<Figurinha> listarTodas() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Figurinha> listarPorIdSelecao(Long idSelecao) {
        if (idSelecao == null) throw new BadRequestException("ID da seleção é obrigatório.");
        return repository.findByIdSelecao(idSelecao);
    }

    public Figurinha saveRequisition(Figurinha figurinha) {
        validar(figurinha);
        return repository.save(figurinha);
    }

    public Figurinha atualizarFigurinha(Long id, Figurinha novaFigurinha) {
        if (id == null) throw new BadRequestException("ID da figurinha é obrigatório.");
        validar(novaFigurinha);
        return repository.findById(id).map(figurinhaExistente -> {
            figurinhaExistente.setNomeJogador(novaFigurinha.getNomeJogador());
            figurinhaExistente.setIdSelecao(novaFigurinha.getIdSelecao());
            figurinhaExistente.setNomeSelecao(novaFigurinha.getNomeSelecao());
            figurinhaExistente.setCodigo(novaFigurinha.getCodigo());
            figurinhaExistente.setItem(novaFigurinha.getItem());
            return repository.save(figurinhaExistente);
        }).orElseThrow(() -> new ResourceNotFoundException("Figurinha não encontrada: " + id));
    }

    @Transactional(readOnly = true)
    public Figurinha buscarPorId(Long id) {
        if (id == null) throw new BadRequestException("ID da figurinha é obrigatório.");
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Figurinha não encontrada: " + id));
    }

    public Figurinha criar(FigurinhaDTO dto) {
        Objects.requireNonNull(dto, "Payload da figurinha é obrigatório.");
        Figurinha f = new Figurinha();
        f.setNomeJogador(dto.getNomeJogador());
        f.setIdSelecao(dto.getIdSelecao());
        f.setNomeSelecao(dto.getNomeSelecao());
        f.setCodigo(dto.getCodigo());
        f.setItem(dto.getItem());
        return saveRequisition(f);
    }

    public Figurinha atualizar(Long id, FigurinhaDTO dto) {
        Objects.requireNonNull(dto, "Payload da figurinha é obrigatório.");
        Figurinha f = new Figurinha();
        f.setNomeJogador(dto.getNomeJogador());
        f.setIdSelecao(dto.getIdSelecao());
        f.setNomeSelecao(dto.getNomeSelecao());
        f.setCodigo(dto.getCodigo());
        f.setItem(dto.getItem());
        return atualizarFigurinha(id, f);
    }

    public void deletarFigurinha(Long id) {
        if (id == null) throw new BadRequestException("ID da figurinha é obrigatório.");
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Figurinha não encontrada: " + id);
        }
        try {
            repository.deleteById(id);
        } catch (DataIntegrityViolationException ex) {
            throw new OperationNotAllowedException("Não é possível remover a figurinha " + id + " pois há vínculos relacionados.");
        }
    }

    private void validar(Figurinha f) {
        Objects.requireNonNull(f, "Entidade figurinha é obrigatória.");
        if (f.getNomeJogador() == null || f.getNomeJogador().isBlank())
            throw new BadRequestException("Nome do jogador é obrigatório.");
        if (f.getCodigo() == null || f.getCodigo().isBlank())
            throw new BadRequestException("Código da figurinha é obrigatório.");
        if (f.getIdSelecao() == null)
            throw new BadRequestException("ID da seleção é obrigatório.");
    }
}
