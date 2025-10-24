package MG_Ejercicios_20_10_2025._1CONDICIONES._1CONDICIONES;

import MG_Ejercicios_20_10_2025._1CONDICIONES.Ejercicio3_Condiciones;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ejercicio3_CondicionesTest {

    @Test
    @DisplayName("3. Leer un número entero y determinar si es negativo.")
    void numNegativo() {
        Assertions.assertTrue(Ejercicio3_Condiciones.numNegativo(5));
    }
}