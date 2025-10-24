package MG_Ejercicios_20_10_2025._1CONDICIONES._1CONDICIONES;

import MG_Ejercicios_20_10_2025._1CONDICIONES.Ejercicio4_Condiciones;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ejercicio4_CondicionesTest {

    @Test
    @DisplayName("4. Leer un número entero de dos dígitos y determinar a cuánto es igual la suma de sus dígitos.")
    void sumNum() {
        Assertions.assertEquals(9, Ejercicio4_Condiciones.sumNum(45));
    }
}