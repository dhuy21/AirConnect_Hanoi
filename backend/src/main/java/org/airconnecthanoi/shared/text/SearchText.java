package org.airconnecthanoi.shared.text;

import java.text.Normalizer;
import java.util.Locale;

/**
 * The searchable copy of a text (convention C-11, NFR-048): lower case, without
 * diacritics, "đ" as "d", single spaces. "Trường THCS Đông Ngạc" becomes
 * "truong thcs dong ngac", so a search typed without diacritics finds it.
 */
public final class SearchText {

	private SearchText() {
	}

	public static String normalize(String text) {
		if (text == null) {
			return null;
		}
		String decomposed = Normalizer.normalize(text.replace('đ', 'd').replace('Đ', 'D'), Normalizer.Form.NFD);
		String withoutMarks = decomposed.replaceAll("\\p{M}", "");
		return withoutMarks.toLowerCase(Locale.ROOT).strip().replaceAll("\\s+", " ");
	}
}
