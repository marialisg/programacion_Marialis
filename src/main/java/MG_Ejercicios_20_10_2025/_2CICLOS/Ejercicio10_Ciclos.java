package MG_Ejercicios_20_10_2025._2CICLOS;

public class Ejercicio10_Ciclos {
   public static int sumarDesdeUnoHasta(int numero) {
       int suma = 0;
       for (int actual = 1; actual <= numero; actual++) {
           suma += actual;
       }
       return suma;
   }
}
