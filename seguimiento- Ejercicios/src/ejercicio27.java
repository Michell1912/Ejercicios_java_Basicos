import java.util.Scanner;

public class ejercicio27 {

    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);

     System.out.println("Ingrese el numero que desea factorizar:");
     int numero = scanner.nextInt();
     long factorial = 1;
     System.out.println("Los factores de " + numero + " son:");

        for (int i = 1; i <= numero; i++) {
            if (numero % i == 0) {
                System.out.println(i);
                factorial *= i;
            }
        }

        System.out.println("El producto de los factores de " + numero + " es: " + factorial);
        scanner.close();    
    }
}
