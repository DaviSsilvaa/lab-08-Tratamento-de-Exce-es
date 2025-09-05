package com.figurinhas.figurinhasfutebol.dto;

import jakarta.validation.constraints.*;

public class PhotoDTO {

    @NotBlank(message = "A URL da foto é obrigatória")
    @Size(max = 255, message = "A URL deve ter no máximo 255 caracteres")
    private String url;

    // Getters e Setters
    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
