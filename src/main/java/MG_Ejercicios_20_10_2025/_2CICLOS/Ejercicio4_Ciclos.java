package MG_Ejercicios_20_10_2025._2CICLOS;

public class Ejercicio4_Ciclos {
    /* 4. Leer dos números y mostrar todos los enteros comprendidos entre ellos. */
    public static void mostrarEntreNumeros(int numero1, int numero2){
        // Asegurarse de que empezamos por el menor
        int inicio = Math.min(numero1, numero2);
        int fin = Math.max(numero1, numero2);

        for (int actual = inicio; actual <= fin; actual++) {
            System.out.println(actual);
        }
    }
}
