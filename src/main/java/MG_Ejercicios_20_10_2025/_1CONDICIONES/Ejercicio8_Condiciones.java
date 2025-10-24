package MG_Ejercicios_20_10_2025._1CONDICIONES;
import java.util.Scanner;
public class Ejercicio8_Condiciones {
    public static Boolean DigitosPrimos_DosDigitos(int numero) {
        int primerDigito = numero / 10;
        int segundoDigito = numero % 10;

        if (primerDigito < 0) primerDigito *= -1;
        if (segundoDigito < 0) segundoDigito *= -1;

        boolean ambosPrimos = (primerDigito == 2 || primerDigito == 3 || primerDigito == 5 || primerDigito == 7) &&
                (segundoDigito == 2 || segundoDigito == 3 || segundoDigito == 5 || segundoDigito == 7);

        if (ambosPrimos)
            System.out.println("ambos son primos");
        else
            System.out.println("no son primos");

        return ambosPrimos;
    }
    }
