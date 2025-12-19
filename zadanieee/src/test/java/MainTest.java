import org.example.Main;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private final Main main = new Main();

    @Test
    void pelne() {
        assertTrue(main.czyPelneZawieranie("2-8,3-7"));
    }

    @Test
    void odwrotne() {
        assertTrue(main.czyPelneZawieranie("6-6,4-6"));
    }

    @Test
    void brak() {
        assertFalse(main.czyPelneZawieranie("2-4,6-8"));
    }

    @Test
    void czesciowe() {
        assertFalse(main.czyPelneZawieranie("5-7,7-9"));
    }

    @Test
    void policz() {
        List<String> dane = List.of(
                "2-4,6-8",
                "2-3,4-5",
                "5-7,7-9",
                "2-8,3-7",
                "6-6,4-6",
                "2-6,4-8"
        );

        assertEquals(2, main.policzPelneZawierania(dane));
    }
}
