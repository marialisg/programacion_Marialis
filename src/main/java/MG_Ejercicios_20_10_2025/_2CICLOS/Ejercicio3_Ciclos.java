package MG_Ejercicios_20_10_2025._2CICLOS;

public class Ejercicio3_Ciclos {
    /*3. Leer un número entero y mostrar todos los divisores exactos
    del número comprendidos entre 1 y el número leído. */
    public static void mostrarDivisores(int numero){
        for (int numeroActual = 1; numeroActual <= numero; numeroActual++) {
            int residuo = numero % numeroActual;
            if (residuo == 0) {
                System.out.println(numeroActual);
            }
        }
    }
}
