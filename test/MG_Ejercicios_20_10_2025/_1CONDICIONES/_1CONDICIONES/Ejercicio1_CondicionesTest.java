package MG_Ejercicios_20_10_2025._1CONDICIONES._1CONDICIONES;

import MG_Ejercicios_20_10_2025._1CONDICIONES.Ejercicio1_Condiciones;
import MG_Ejercicios_20_10_2025._1CONDICIONES.Ejercicio2_Condiciones;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Ejercicio1_CondicionesTest {

    @Test
    @DisplayName("Determinar si es un numero terminado en 4")
    void verificarNumero() {
        assertTrue(Ejercicio1_Condiciones.verificarNumero(94));
    }
}