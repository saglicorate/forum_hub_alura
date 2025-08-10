package com.alura.forumhub.dto;

import com.alura.forumhub.model.StatusTopico;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TopicoResponseDTO {
    
    private Long id;
    private String titulo;
    private String mensagem;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
    private StatusTopico status;
    private String curso;
    private String autorNome;
    private String autorLogin;
}
