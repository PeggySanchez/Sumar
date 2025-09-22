package pe.com.bcp.logica;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class SumaTest {

	@Test
    public void SumaTest() {
        Suma suma = new Suma();
        int resultado = suma.sumar(5, 3);
        assertEquals(8, resultado, "La suma debe ser 8");
    }

    @Test
    public void SumaTestNumerosNegativos() {
        Suma suma = new Suma();
        int resultado = suma.sumar(-5, -7);
        assertEquals(-12, resultado, "La suma debe ser -12");
    }
}
