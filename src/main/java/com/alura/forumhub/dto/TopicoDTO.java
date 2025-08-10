package com.alura.forumhub.dto;

import com.alura.forumhub.model.StatusTopico;
// import com.alura.forumhub.validation.TopicoUnico;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
// @TopicoUnico
public class TopicoDTO {
    
    @NotBlank(message = "Título é obrigatório")
    @Size(min = 5, max = 255, message = "Título deve ter entre 5 e 255 caracteres")
    private String titulo;
    
    @NotBlank(message = "Mensagem é obrigatória")
    @Size(min = 10, message = "Mensagem deve ter pelo menos 10 caracteres")
    private String mensagem;
    
    @NotBlank(message = "Curso é obrigatório")
    @Size(min = 2, max = 100, message = "Curso deve ter entre 2 e 100 caracteres")
    private String curso;
    
    // Status é opcional, será definido automaticamente como ABERTO
    private StatusTopico status;
}
