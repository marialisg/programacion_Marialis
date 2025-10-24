package MG_Ejercicios_20_10_2025._2CICLOS;

public class Ejercicio2_Ciclos {
    /* 2. Leer un número entero y mostrar todos los
    pares comprendidos entre 1 y el número leído. */
    public static void mostrarPares(int numero){
        for (int numeroActual = 1; numeroActual <= numero; numeroActual++) {
            if (numeroActual % 2 == 0) { // verifica si es par
                System.out.println(numeroActual); // imprime el número par
            }
        }
    }
}
