package MG_Ejercicios_20_10_2025._1CONDICIONES;

public class Ejercicio9_Condiciones {
    public static boolean unDigitoEsMultiploDelOtro(int numero) {
    int primerDigito = Math.abs(numero / 10);
    int segundoDigito = Math.abs(numero % 10);
    if (primerDigito == 0 || segundoDigito == 0) return false;
    return primerDigito % segundoDigito == 0 || segundoDigito % primerDigito == 0;
    }
}
