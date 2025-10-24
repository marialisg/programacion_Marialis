package MG_Ejercicios_20_10_2025._1CONDICIONES;

public class Ejercicio5_Condiciones {
    // 5. Leer un número entero de dos dígitos y determinar si ambos dígitos son pares.
    public static Boolean verificarPares(int numero){
        int primerDigito = numero / 10;
        int segundoDigito = numero % 10;
        if (primerDigito % 2 == 0 && segundoDigito % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }
}
