package com.alura.forumhub.validation;

import com.alura.forumhub.repository.TopicoRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TopicoUnicoValidator implements ConstraintValidator<TopicoUnico, TopicoUnicoRequest> {
    
    private final TopicoRepository topicoRepository;
    
    @Override
    public boolean isValid(TopicoUnicoRequest request, ConstraintValidatorContext context) {
        if (request == null || request.getTitulo() == null || request.getMensagem() == null) {
            return true;
        }
        
        return !topicoRepository.existsByTituloAndMensagem(request.getTitulo(), request.getMensagem());
    }
}
