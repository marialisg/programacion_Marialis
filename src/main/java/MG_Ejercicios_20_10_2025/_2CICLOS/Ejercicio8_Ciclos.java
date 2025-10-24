package MG_Ejercicios_20_10_2025._2CICLOS;

public class Ejercicio8_Ciclos {
    public class ejer8_mg {
        public static String ParesDe20A200() {
            String resultado = "";
            for (int numero = 20; numero <= 200; numero += 2)
                resultado += numero + "\n";
            return resultado;
        }
    }
}
