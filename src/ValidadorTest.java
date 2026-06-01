import org.junit.Test;
import static org.junit.Assert.*;

public class ValidadorTest {

    private Validador validador = new Validador();

    @Test
    public void testMaiorDeIdade19() {
        assertTrue(validador.maiorDeIdade(19));
    }

    @Test
    public void testMenorDeIdade17() {
        assertFalse(validador.maiorDeIdade(17));
    }

    @Test
    public void testIdadeExata18() {
        assertTrue(validador.maiorDeIdade(18));
    }
}