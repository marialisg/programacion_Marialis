package EjerRandomExplicacion;
public class Numeros {
    //Determine si un num es primo
    public static Boolean numPrimo(int num) {
        var contador = 0;
        for (int i=1; i<=num; i++) {
            if(num%i==0){
                contador++;
            }
        }
        System.out.println("Divisores exactos son: " + contador);
        if(contador==2){
            return true;
        }
        else {
            return false;
        }
    }

    // Determine si un numero es perfecto
    public static Boolean numPerfecto(int num) {
        var suma = 0;
        for (int i=1; i<num; i++) {
            if(num%i==0){
                suma+=i;
            }
        }
        System.out.println("Suma de divisores exactos son: " + suma);
        if(suma==num){
            return true;
        }
        else {
            return false;
        }
    }

    /* Basando se en el programa de los numeros perfectos genere la cantidad
    de numeros perfecto entre un rango, dado ejemplo x=10 hasta y=100; */
    public class ejerPerfectos {
        public static int contarNumerosPerfectos(int inicio, int fin) {
            int cantidad = 0;

            for (int numero = inicio; numero <= fin; numero++) {
                int sumaDivisores = 0;

                for (int divisor = 1; divisor < numero; divisor++) {
                    if (numero % divisor == 0) sumaDivisores += divisor;
                }

                if (sumaDivisores == numero) cantidad++;
            }

            return cantidad;
        }
    }

}

