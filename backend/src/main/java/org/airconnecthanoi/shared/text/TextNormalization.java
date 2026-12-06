package org.airconnecthanoi.shared.text;

import java.beans.PropertyEditorSupport;
import java.text.Normalizer;

import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JacksonModule;
import tools.jackson.databind.deser.jdk.StringDeserializer;
import tools.jackson.databind.deser.std.StdScalarDeserializer;
import tools.jackson.databind.module.SimpleModule;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.InitBinder;

/**
 * All text input is stored in Unicode NFC (NFR-047): JSON bodies and request
 * parameters are normalised before any controller sees them, so a Vietnamese
 * letter typed in decomposed form is stored, compared and counted as one character.
 */
@Configuration
public class TextNormalization {

	public static String nfc(String text) {
		return text == null ? null : Normalizer.normalize(text, Normalizer.Form.NFC);
	}

	/** Registered by Spring Boot in the application's JSON mapper. */
	@Bean
	JacksonModule nfcStringModule() {
		return new SimpleModule("nfc-strings").addDeserializer(String.class, new NfcStringDeserializer());
	}

	static final class NfcStringDeserializer extends StdScalarDeserializer<String> {

		NfcStringDeserializer() {
			super(String.class);
		}

		@Override
		public String deserialize(JsonParser parser, DeserializationContext context) {
			return nfc(StringDeserializer.instance.deserialize(parser, context));
		}
	}

	/** Request parameters, path variables and form fields. */
	@ControllerAdvice
	public static class Binding {

		@InitBinder
		void normaliseStrings(WebDataBinder binder) {
			binder.registerCustomEditor(String.class, new PropertyEditorSupport() {
				@Override
				public void setAsText(String text) {
					setValue(nfc(text));
				}
			});
		}
	}
}
