package com.estante.livros.dto;

import com.estante.livros.model.StatusLeitura;

public record LivroResponseDTO(
        Long id,
        String titulo,
        String autor,
        String genero,
        Integer anoPublicacao,
        StatusLeitura statusLeitura,
        Integer nota
) {
}
