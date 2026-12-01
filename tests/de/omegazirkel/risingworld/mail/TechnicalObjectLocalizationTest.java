package de.omegazirkel.risingworld.mail;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class TechnicalObjectLocalizationTest {
    @Test
    public void resolvesOnlyKnownTechnicalObjectAliases() {
        assertEquals("de:object.technicalwaterdrops.name", TechnicalObjectLocalization.resolve(
                "object.technical_waterdrops.name", "de", (language, key) -> language + ":" + key));
        assertEquals("en:object.technicalsmoke.name", TechnicalObjectLocalization.resolve(
                "technical_smoke", "en", (language, key) -> language + ":" + key));
        assertNull(TechnicalObjectLocalization.resolve("smoke", "de", (language, key) -> "wrong"));
        assertNull(TechnicalObjectLocalization.resolve("technical_smoke", "de", (language, key) -> key));
        assertNull(TechnicalObjectLocalization.resolve(null, "de", (language, key) -> "wrong"));
    }
}
