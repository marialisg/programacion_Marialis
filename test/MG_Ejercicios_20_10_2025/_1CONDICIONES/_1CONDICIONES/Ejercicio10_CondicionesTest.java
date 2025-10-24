package MG_Ejercicios_20_10_2025._1CONDICIONES._1CONDICIONES;

import MG_Ejercicios_20_10_2025._1CONDICIONES.Ejercicio10_Condiciones;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ejercicio10_CondicionesTest {

    @Test
    @DisplayName("10. Leer un número entero de dos dígitos y determinar si los dos dígitos son iguales")
    void digitosIguales_DosDigitos() {
        Assertions.assertTrue(Ejercicio10_Condiciones.DigitosIguales_DosDigitos(33));
    }
}