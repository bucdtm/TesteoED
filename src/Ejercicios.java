import java.util.List;

public class Ejercicios {

    // EJERCICIO 1
    public int multiplicar(int a, int b) {
        return a * b;
    }
    // EJERCICIO 2
    public boolean esPositivo(int numero) {
        return numero > 0;
    }

    // EJERCICIO 3
    public double mediaArray(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("El array no puede estar vacío ni ser nulo");
        }
        int suma = 0;
        for (int num : arr) {
            suma += num;
        }
        return (double) suma / arr.length;
    }

    // EJERCICIO 4
    public boolean buscarEnLista(List<Integer> lista, int numero) {
        if (lista == null) return false;
        return lista.contains(numero);
    }

    // EJERCICIO 5
    public String invertirCadena(String cadena) {
        if (cadena == null) return null;
        return new StringBuilder(cadena).reverse().toString();
    }
}