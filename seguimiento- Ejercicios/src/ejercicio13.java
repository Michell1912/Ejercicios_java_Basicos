import java.util.Scanner;

public class ejercicio13 {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

     double d, v1, v2, velocidadRelativa, tiempoHoras, tiempoMinutos;

     System.out.println("Ingrese la distancia entre los dos vehículos (en km):");
     d = sc.nextDouble();

     System.out.println("Ingrese la velocidad del primer vehículo (en km/h):");
     v1 = sc.nextDouble();

     System.out.println("Ingrese la velocidad del segundo vehículo (en km/h):");
     v2 = sc.nextDouble();

        if (v1 > v2) {
         velocidadRelativa = v1 - v2;
        } 
        else {
          velocidadRelativa = v2 - v1;
        }

      tiempoHoras = d / velocidadRelativa;
      tiempoMinutos = tiempoHoras * 60;

      System.out.println("El vehiculo mas rapido que alcanza al otro en: " + String.format("%.2f", tiempoMinutos) + " minutos.");
      sc.close();
    }
}
