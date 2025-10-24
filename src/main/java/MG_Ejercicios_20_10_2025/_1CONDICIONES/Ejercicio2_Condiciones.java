package MG_Ejercicios_20_10_2025._1CONDICIONES;

public class Ejercicio2_Condiciones {
    public static Boolean verificarNumero(int numero){
        /*verifica si el número está entre 100 y 999 o entre -100 y -999*/
        if (numero >= 100 && numero <= 999 || numero <= -100 && numero >= -999) {
            return true;
        } else {
            return false;
        }
    }
}
