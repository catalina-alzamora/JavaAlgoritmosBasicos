import java.util.ArrayList;

import clases.Algoritmos;

public class Aplicacion {
    public static void main(String [] args){
       System.out.println("**********Probando esPar()*************");
       boolean numeroPar = Algoritmos.esPar(6);
       boolean numeroImpar = Algoritmos.esPar(177);
       System.out.println("¿es 6 par? " + numeroPar);
       System.out.println("¿es 177 par? " + numeroImpar);

       System.out.println("**********Probando esPrimo()***********");
       boolean numeroNoPrimo = Algoritmos.esPrimo(250);
       boolean numeroPrimo = Algoritmos.esPrimo(2);
       System.out.println("¿es 250 primo? " + numeroNoPrimo);
       System.out.println("¿es 7 primo? " + numeroPrimo);

       System.out.println("******Probando stringEnReversa()*********");
       String reversa = Algoritmos.stringEnReversa("abcdefg");
       System.out.println("abcdefg -> " + reversa);

       System.out.println("*******Probando esPalindromo()**********");
       Boolean palindromo = Algoritmos.esPalindromo("Oso");
       System.out.println("¿Es Oso un palindromo? " + palindromo);

       System.out.println("*******Probando secuenciaFizzBuzz()*********");
       ArrayList<String> lista = Algoritmos.secuenciaFizzBuzz(15);
       for (String elemento : lista) {
            System.out.println(elemento);
        }
   }
}
