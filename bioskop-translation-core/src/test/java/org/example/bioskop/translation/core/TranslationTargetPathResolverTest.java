package org.example.bioskop.translation.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TranslationTargetPathResolverTest {
    private final TranslationTargetPathResolver resolver = new TranslationTargetPathResolver();

    @Test
    void replacesRegionalSourceSuffixWithTargetTag() {
        assertEquals("/source/exercise-pt-BR.srt", resolver.resolve("/source/exercise-en-US.srt", "pt-BR", null));
        assertEquals("/source/exercise-es-419.srt", resolver.resolve("/source/exercise-en.srt", "es-419", null));
        assertEquals("/source/exercise-pt-PT.srt", resolver.resolve("/source/exercise-es-419.srt", "pt-PT", null));
    }

    @Test
    void acceptsLowercaseRegionalTagsAndPreservesTheirCasing() {
        assertEquals("/source/exercise-pt-br.srt", resolver.resolve("/source/exercise-en.srt", "pt-br", null));
        assertEquals("/source/exercise-es-419.srt",
            resolver.resolve("/source/exercise-pt-br.srt", "es-419", null));
    }

    @Test
    void rejectsPathSeparatorsInTargetLanguage() {
        assertThrows(IllegalArgumentException.class, () -> resolver.resolve("/source/exercise-en.srt", "es/ES", null));
    }
}
