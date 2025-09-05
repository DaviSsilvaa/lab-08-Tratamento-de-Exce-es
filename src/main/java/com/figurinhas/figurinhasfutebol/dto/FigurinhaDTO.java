package com.figurinhas.figurinhasfutebol.dto;

import com.figurinhas.figurinhasfutebol.validation.SelecaoCopa2022;
import jakarta.validation.constraints.*;
import java.util.List;

public class FigurinhaDTO {

    @NotBlank(message = "O nome do jogador é obrigatório")
    private String nomeJogador;

    @NotNull(message = "O ID da seleção é obrigatório")
    private Long idSelecao;

    @NotBlank(message = "O nome da seleção é obrigatório")
    @SelecaoCopa2022(message = "A seleção deve ser uma participante da Copa do Mundo de 2022")
    private String nomeSelecao;

    @NotBlank(message = "O código é obrigatório")
    private String codigo;

    @NotBlank(message = "O item é obrigatório")
    private String item;

    private List<Long> albumIds;

    // Getters e Setters
    public String getNomeJogador() {
        return nomeJogador;
    }

    public void setNomeJogador(String nomeJogador) {
        this.nomeJogador = nomeJogador;
    }

    public Long getIdSelecao() {
        return idSelecao;
    }

    public void setIdSelecao(Long idSelecao) {
        this.idSelecao = idSelecao;
    }

    public String getNomeSelecao() {
        return nomeSelecao;
    }

    public void setNomeSelecao(String nomeSelecao) {
        this.nomeSelecao = nomeSelecao;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public List<Long> getAlbumIds() {
        return albumIds;
    }

    public void setAlbumIds(List<Long> albumIds) {
        this.albumIds = albumIds;
    }
}
