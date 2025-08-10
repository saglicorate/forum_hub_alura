package com.alura.forumhub.validation;

import lombok.Data;

@Data
public class TopicoUnicoRequest {
    private String titulo;
    private String mensagem;
}
