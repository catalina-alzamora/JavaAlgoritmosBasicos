package clases;
import java.util.ArrayList;

public class Algoritmos {
    public static boolean esPar(int n) {
        if (n % 2 != 0) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean esPrimo(int n) {
        if (n <= 1)
            return false;
        if (n == 2)
            return true;
        if (n % 2 == 0)
            return false;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    public static String stringEnReversa(String str) {
        String reversa = new StringBuilder(str).reverse().toString();
        return reversa;
    }

    public static boolean esPalindromo(String str) {
        String invertida = stringEnReversa(str);
        return invertida.equalsIgnoreCase(str);
    }

    public static ArrayList<String> secuenciaFizzBuzz(int limite) {
        ArrayList<String> secuencia = new ArrayList<>();
        for (int i = 1; i <= limite; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                secuencia.add("FizzBuzz"); 
            } else if (i % 3 == 0) {
                secuencia.add("Fizz");
            } else if (i % 5 == 0) {
                secuencia.add("Buzz");
            } else {
                secuencia.add(String.valueOf(i));
            }
        }
            return secuencia;
    }
}