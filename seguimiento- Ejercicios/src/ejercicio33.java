import java.util.Scanner;

public class ejercicio33 {
     public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      double base, exponente, resultado = 1;
      
      System.out.println("Ingrese la base:");
      base = scanner.nextDouble();
      System.out.println("Ingrese el exponente:");
      exponente = scanner.nextDouble();
      
       for (int i = 1; i <= exponente; i++) {
         resultado = resultado * base;
        }  
      
      System.out.println("El resultado es: " + resultado);
      
      scanner.close();
   }
}

