import java.util.Scanner;

public class ejercicio32 {
   public static void main(String[] args) {
     // 32. Escribir un programa que imprima la tabla de multiplicar del numero ingresado por el usuario.

     Scanner scanner = new Scanner(System.in);
     int numero;

     System.out.println("Ingrese un numero:");
     numero = scanner.nextInt();

       for (int i = 1; i <= 10; i++) {
         System.out.println(numero + "x" + i + " = " + (numero * i));
        }  

        scanner.close();
    }
}
