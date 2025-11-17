// Nombre del estudiante: Elizabeth López Fonseca
// Fecha: 15/11/2025
// Descripción: Programa que calcula el factorial de los números del 1 al 13

package cacula.el.factorial;

public class Main {

    public static void main(String[] args) {

        // Crear un objeto de la clase Factorial
        Factorial f = new Factorial();

        // Mostrar factoriales de 1 a 13
        for (int i = 1; i <= 13; i++) {
            long respuesta = f.calcular(i);
            System.out.println("El factorial de " + i + " es: " + respuesta);
        }
    }
}
