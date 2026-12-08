package cz.vse.zachrana.engine;

import java.text.Normalizer;
import java.util.Locale;

/**
 * Pomocná třída pro normalizaci textových vstupů od hráče (odstranění diakritiky,
 * převod na malá písmena a sjednocení mezer).
 */
public final class TextNormalizer {

    private TextNormalizer() {
    }

    /**
     * Normalizuje vstupní řetězec pro bezproblémové porovnávání příkazů a názvů entit.
     *
     * @param input vstupní text od uživatele (může být {@code null})
     * @return normalizovaný řetězec bez diakritiky, malými písmeny a se sjednocenými mezerami
     */
    public static String normalize(String input) {
        if (input == null) {
            return "";
        }
        String decomposed = Normalizer.normalize(input, Normalizer.Form.NFD);
        String withoutDiacritics = decomposed.replaceAll("\\p{M}", "");
        return withoutDiacritics
                .trim()
                .toLowerCase(Locale.ROOT)
                .replaceAll("\\s+", " ");
    }
}
