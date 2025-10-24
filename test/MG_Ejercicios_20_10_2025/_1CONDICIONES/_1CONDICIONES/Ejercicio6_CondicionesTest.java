package MG_Ejercicios_20_10_2025._1CONDICIONES._1CONDICIONES;

import MG_Ejercicios_20_10_2025._1CONDICIONES.Ejercicio6_Condiciones;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class Ejercicio6_CondicionesTest {

    @Test
    @DisplayName("6. Leer un número entero de dos dígitos menor que 20 y determinar si es primo.")
    void primoYDosDigitos() {
        Assertions.assertTrue(Ejercicio6_Condiciones.PrimoYDosDigitos(13));
    }
}