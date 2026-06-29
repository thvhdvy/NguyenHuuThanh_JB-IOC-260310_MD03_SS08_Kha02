package com.example.mutilpartfilemanagement.validation.annotation;

import com.example.mutilpartfilemanagement.validation.validator.FileExtensionValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = FileExtensionValidator.class)
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD})
public @interface FileExtension {
    String message() default "Invalid file extension.";

    String[] extensions() default {};

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
