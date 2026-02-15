import java.util.Scanner;

public class ejercicio032 {

    public static void main(String[] args) {
       //32. Escribir un programa que determine si un numero ingresado por el usuario es primo o no.

        Scanner scanner = new Scanner(System.in);
        int numero, divisor = 0;

        System.out.println("Ingrese un numero:");
        numero = scanner.nextInt();

        for (int i = 1; i <= numero; i++) {
            if (numero % i == 0) {
                divisor++;
            }
        }
        if (divisor == 2) {
            System.out.println("El numero es primo");
        } else {
            System.out.println("El numero no es primo");
        }   
        scanner.close();
    }
}
