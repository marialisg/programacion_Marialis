package MG_Ejercicios_20_10_2025._1CONDICIONES;

public class Ejercicio6_Condiciones {
    public static Boolean PrimoYDosDigitos(int numero) {
        if (numero < 10 || numero >= 20) {
            System.out.println("El número debe estar entre 10 y 19");
            return false;
        }

        int contador = 0;
        for (int i = 1; i <= numero; i++) {
            if (numero % i == 0) {
                contador++;
            }
        }

        return contador == 2; // es primo si tiene exactamente 2 divisores
    }
}
