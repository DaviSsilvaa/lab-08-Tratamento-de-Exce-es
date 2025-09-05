package com.figurinhas.figurinhasfutebol.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = SelecaoCopa2022Validator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface SelecaoCopa2022 {
    String message() default "A seleção deve ser uma participante da Copa do Mundo de 2022";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
