package MG_Ejercicios_20_10_2025._2CICLOS;

public class Ejercicio9_Ciclos {
    public static String TerminadosEnSeis() {
        String resultado = "";
        for (int numero = 25; numero <= 205; numero++)
            if (numero % 10 == 6) resultado += numero + "\n";
        return resultado;
    }
}
