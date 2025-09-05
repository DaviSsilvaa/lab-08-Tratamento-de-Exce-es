package com.figurinhas.figurinhasfutebol.dto;

public class AlbumResponseDTO {
    private Long id;
    private String titulo;

    public AlbumResponseDTO() {}

    public AlbumResponseDTO(Long id, String titulo) {
        this.id = id;
        this.titulo = titulo;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}
