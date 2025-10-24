package MG_Ejercicios_20_10_2025._1CONDICIONES._1CONDICIONES;

import MG_Ejercicios_20_10_2025._1CONDICIONES.Ejercicio2_Condiciones;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Ejercicio2_CondicionesTest {

    @Test
    @DisplayName("Prueba digito 4")
    void verificarNumero() {
        assertTrue(Ejercicio2_Condiciones.verificarNumero(887));
    }
}