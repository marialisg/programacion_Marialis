package MG_Ejercicios_20_10_2025._1CONDICIONES._1CONDICIONES;

import MG_Ejercicios_20_10_2025._1CONDICIONES.Ejercicio7_Condiciones;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ejercicio7_CondicionesTest {

    @Test
    @DisplayName("7. Leer un número entero de dos dígitos y determinar si es primo y además si es negativo. ")
    void primo_DosDigitos_Negativo() {
        Assertions.assertTrue(Ejercicio7_Condiciones.Primo_DosDigitos_Negativo(-13));
    }
}