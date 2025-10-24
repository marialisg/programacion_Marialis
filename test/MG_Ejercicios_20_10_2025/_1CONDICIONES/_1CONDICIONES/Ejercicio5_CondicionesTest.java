package MG_Ejercicios_20_10_2025._1CONDICIONES._1CONDICIONES;

import MG_Ejercicios_20_10_2025._1CONDICIONES.Ejercicio5_Condiciones;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ejercicio5_CondicionesTest {

    @Test
    @DisplayName("5. Leer un número entero de dos dígitos y determinar si ambos dígitos son pares.")
    void verificarPares() {
        Assertions.assertFalse(Ejercicio5_Condiciones.verificarPares(27));
    }
}