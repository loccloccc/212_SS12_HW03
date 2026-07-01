package org.example.bt3.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

/**
 * Annotation kiểm tra tính hợp lệ của số CCCD Việt Nam (12 chữ số).
 */
@Documented
@Constraint(validatedBy = ValidCitizenIdValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidCitizenId {
    String message() default "Số CCCD không hợp lệ (phải gồm 12 chữ số và đúng định dạng)";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
