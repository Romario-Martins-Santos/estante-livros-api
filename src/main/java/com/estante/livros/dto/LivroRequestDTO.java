package com.estante.livros.dto;

import com.estante.livros.model.StatusLeitura;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LivroRequestDTO(
        @NotBlank String titulo,
        @NotBlank String autor,
        String genero,
        Integer anoPublicacao,
        @NotNull StatusLeitura statusLeitura,
        Integer nota
) {
}
