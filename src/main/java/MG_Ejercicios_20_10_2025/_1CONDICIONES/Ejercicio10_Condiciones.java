package MG_Ejercicios_20_10_2025._1CONDICIONES;

public class Ejercicio10_Condiciones {
    public static Boolean DigitosIguales_DosDigitos(int numero) {
        int primerDigito = numero / 10;
        int segundoDigito = numero % 10;

        if (primerDigito < 0) primerDigito *= -1;
        if (segundoDigito < 0) segundoDigito *= -1;

        boolean iguales = primerDigito == segundoDigito;

        if (iguales)
            System.out.println("los dos dígitos son iguales");
        else
            System.out.println("los dígitos son diferentes");

        return iguales;
    }
}
