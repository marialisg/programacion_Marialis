package MG_Ejercicios_20_10_2025._1CONDICIONES;

public class Ejercicio4_Condiciones {
    // 4. Leer un número entero de dos dígitos y determinar a cuánto es igual la suma de sus dígitos.
    public static int sumNum(int num) {
        int primerDigito = num / 10;
        int segundoDigito = num % 10;
        int resultado = primerDigito + segundoDigito;
        return resultado;
    }
}
