import clases.Algoritmos;

public class Aplicacion {
    public static void main(String[] args) {

        System.out.println(Algoritmos.esPar(4));     
        System.out.println(Algoritmos.esPrimo(7));   
        System.out.println(Algoritmos.stringEnReversa("Hola")); 
        System.out.println(Algoritmos.esPalindromo("oso"));     
        Algoritmos.secuenciaFizzBuzz(15);
    }
}