package EjerRandomExplicacion;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NumerosTest {

    @Test
    @DisplayName("Determinar si un num es primo")
    void numPrimo() {
        assertTrue(Numeros.numPrimo(5));
    }

    @Test
    @DisplayName("Determinar si un numero es perfecto")
    void numPerfecto() {
        assertTrue(Numeros.numPerfecto(28));
    }
}