package cacula.el.factorial;

public class Factorial {
    
    //Metodo para calcular el factorial de un número
    public long calcular(int n) {
        long resultado = 1;

        for (int i = 1; i <= n; i++) {
            resultado *= i;
        }

        return resultado;
    }
}

