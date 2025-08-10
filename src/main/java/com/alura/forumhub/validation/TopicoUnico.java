package com.alura.forumhub.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = TopicoUnicoValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface TopicoUnico {
    String message() default "Já existe um tópico com este título e mensagem";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
