package org.airconnecthanoi.shared.text;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.ElementType.RECORD_COMPONENT;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Payload;

/**
 * Length limit counted in characters (Unicode code points of the NFC text), not in
 * UTF-16 units as {@code @Size} does (NFR-047). A null value is valid.
 */
@Documented
@Constraint(validatedBy = CharacterLength.Validator.class)
@Target({ FIELD, PARAMETER, RECORD_COMPONENT })
@Retention(RUNTIME)
public @interface CharacterLength {

	int min() default 0;

	int max() default Integer.MAX_VALUE;

	String message() default "must be between {min} and {max} characters";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};

	class Validator implements ConstraintValidator<CharacterLength, CharSequence> {

		private int min;

		private int max;

		@Override
		public void initialize(CharacterLength annotation) {
			this.min = annotation.min();
			this.max = annotation.max();
		}

		@Override
		public boolean isValid(CharSequence value, ConstraintValidatorContext context) {
			if (value == null) {
				return true;
			}
			long length = TextNormalization.nfc(value.toString()).codePoints().count();
			return length >= min && length <= max;
		}
	}
}
