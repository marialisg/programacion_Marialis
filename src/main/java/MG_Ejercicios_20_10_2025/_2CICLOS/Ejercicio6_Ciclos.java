package MG_Ejercicios_20_10_2025._2CICLOS;
import java.util.Scanner;
public class Ejercicio6_Ciclos {
/*6. Leer un número entero de tres dígitos y mostrar todos los enteros
comprendidos entre 1 y cada uno de los dígitos. */
public class ejer6_mg {
    public static String mostrarNumerosHastaCadaDigito(int numero) {
        int dig1 = numero / 100;
        int dig2 = (numero / 10) % 10;
        int dig3 = numero % 10;

        String resultado = "";

        for (int i = 1; i <= dig1; i++) resultado += i + "\n";
        for (int i = 1; i <= dig2; i++) resultado += i + "\n";
        for (int i = 1; i <= dig3; i++) resultado += i + "\n";

        return resultado;
    }
}}
