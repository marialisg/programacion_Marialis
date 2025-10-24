package MG_Ejercicios_20_10_2025._1CONDICIONES;

public class Ejercicio7_Condiciones {
    public static Boolean Primo_DosDigitos_Negativo(int numero) {
        if (numero < -99 || numero > -10) {
            System.out.println("El número debe ser negativo y tener dos dígitos (-99 a -10).");
            return false;
        }
        int contador = 0;

        for (int i = -1; i >= numero; i--) {
            if (numero % i == 0) {
                contador++;
            }
        }

        if (contador == 2) {
            System.out.println("El número " + numero + " es primo.");
        } else {
            System.out.println("El número " + numero + " no es primo.");
        }
        return contador == 2;
    }
}