package org.example.bt3.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Validator kiểm tra số CCCD (Citizen ID) gồm 12 chữ số.
 */
public class ValidCitizenIdValidator implements ConstraintValidator<ValidCitizenId, String> {

    @Override
    public void initialize(ValidCitizenId constraintAnnotation) {
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return false;
        }
        // Kiểm tra xem có đúng 12 chữ số hay không
        return value.matches("^\\d{12}$");
    }
}
