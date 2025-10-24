package MG_Ejercicios_20_10_2025._1CONDICIONES._1CONDICIONES;

import MG_Ejercicios_20_10_2025._1CONDICIONES.Ejercicio8_Condiciones;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ejercicio8_CondicionesTest {

    @Test
    @DisplayName("8. Leer un número entero de dos dígitos y determinar si sus dos dígitos son primos. ")
    void digitosPrimos_DosDigitos() {
        Assertions.assertTrue(Ejercicio8_Condiciones.DigitosPrimos_DosDigitos(-73));
    }
}