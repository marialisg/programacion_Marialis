package MG_Ejercicios_20_10_2025._1CONDICIONES;

public class Ejercicio1_Condiciones {
    /*Lee un num entero y determinar si es un numero terminado en 4*/
    /*leer un num*/
    /*dividir entre 10 y obtener el residuo*/
    /*verificar si es igual a 4*/
    /*imprimir true o false*/
    public static Boolean verificarNumero (int numero){
        var residuo=numero%10;
        System.out.println(residuo);
        if(residuo==4) {
            return true;
        }
        else {
            return false;
        }
    }
}