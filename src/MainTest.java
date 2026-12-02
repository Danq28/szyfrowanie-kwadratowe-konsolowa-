import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {
    @Test
    void testSzyfKwadratowyIdealnyKwadrat() {
        String wynik = Main.szyfKwadratowy("test");
        assertEquals("tset", wynik);
    }

    @Test
    void testSzyfKwadratowyKrotkiTekst() {
        String wynik = Main.szyfKwadratowy("a");
        assertEquals("a", wynik);
    }

    @Test
    void testSzyfKwadratowyDopelnienie() {
        String wynik = Main.szyfKwadratowy("abc");
        assertEquals("acb_", wynik);
    }
}