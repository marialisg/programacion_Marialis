package MG_Ejercicios_20_10_2025._2CICLOS;

public class Ejercicio5_Ciclos {
    // 5. Leer dos números y mostrar todos los números terminados en 4 comprendidos entre ellos
    public static void mostrarNumerosTerminadosEn4(int numero1, int numero2){
        int inicio = numero1;
        int fin = numero2;

        // Si el primer número es mayor, cambiar
        if (numero1 > numero2) {
            inicio = numero2;
            fin = numero1;
        }

        for (int actual = inicio; actual <= fin; actual++) {
            if (actual % 10 == 4) { // verifica si termina en 4
                System.out.println(actual);
            }
        }
    }
}
