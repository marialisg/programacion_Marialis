package MG_Ejercicios_20_10_2025._1CONDICIONES._1CONDICIONES;

import MG_Ejercicios_20_10_2025._1CONDICIONES.Ejercicio9_Condiciones;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ejercicio9_CondicionesTest {

    @Test
    @DisplayName("9. Leer un número entero de dos dígitos y determinar si un dígito es múltiplo del otro. ")
    void unDigitoEsMultiploDelOtro() {
        Assertions.assertTrue(Ejercicio9_Condiciones.unDigitoEsMultiploDelOtro(63));
    }
}