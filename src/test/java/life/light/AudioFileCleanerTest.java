package life.light;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AudioFileCleanerTest {

    @Test
    @DisplayName("devrait supprimer les espaces au début et à la fin du fichier")
    void shouldRemoveSpacesAtTheBeginningAndEndOfTheFileName() {
        AudioFileCleaner cleaner = new AudioFileCleaner();
        String result = cleaner.cleanFileName("  audio file.mp3  ");
        assertEquals("audio file.mp3", result);
    }
}
