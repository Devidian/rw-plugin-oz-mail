package de.omegazirkel.risingworld.mail;

import java.util.Locale;
import java.util.function.BiFunction;

import net.risingworld.api.Server;

/** Resolves the two technical object names whose definition keys differ from the game catalog. */
final class TechnicalObjectLocalization {
    private TechnicalObjectLocalization() { }

    static String resolve(String value, String language) {
        return resolve(value, language, Server::getLocalizedString);
    }

    static String resolve(String value, String language, BiFunction<String, String, String> lookup) {
        if (value == null) return null;
        String id = switch (value.strip().toLowerCase(Locale.ROOT)) {
            case "technical_waterdrops", "technicalwaterdrops",
                    "object.technical_waterdrops.name", "object.technicalwaterdrops.name" -> "technicalwaterdrops";
            case "technical_smoke", "technicalsmoke",
                    "object.technical_smoke.name", "object.technicalsmoke.name" -> "technicalsmoke";
            default -> null;
        };
        if (id == null) return null;
        String key = "object." + id + ".name";
        String translation = lookup.apply(language == null || language.isBlank() ? "en" : language, key);
        return translation == null || translation.isBlank() || key.equals(translation) ? null : translation.trim();
    }
}
