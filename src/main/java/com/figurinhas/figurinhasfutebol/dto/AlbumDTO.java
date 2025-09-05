package com.figurinhas.figurinhasfutebol.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public class AlbumDTO {

    @NotNull(message = "O ID do usuário é obrigatório")
    private Long userId;

    private String titulo;

    private List<Long> figurinhaIds;

    // Getters e Setters
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<Long> getFigurinhaIds() {
        return figurinhaIds;
    }

    public void setFigurinhaIds(List<Long> figurinhaIds) {
        this.figurinhaIds = figurinhaIds;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}
