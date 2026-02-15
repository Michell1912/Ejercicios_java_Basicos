import java.util.Scanner;

public class ejercicio23 {
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      double precioInicial, precioFinal, ganancia;
      int kilos, tamaño;
      char tipo;

        System.out.println("Ingrese el precio inicial por kilo de uva:");
        precioInicial = scanner.nextDouble();
        System.out.println("ingrese los kilos de uva:");
        kilos = scanner.nextInt();
        System.out.println("Ingrese el tipo de uva (A o B):");
        tipo = scanner.next().charAt(0);
        System.out.println("Ingrese el tamaño de la uva (1 o 2):");
        tamaño = scanner.nextInt();
    
        precioFinal = precioInicial; // Se inicializa el precio final con el precio inicial
      switch (tipo) {
        case 'A':
            if(tamaño == 1){
            precioFinal = precioInicial + 0.20;
            }
            else {
                if(tamaño == 2) {
                 precioFinal = precioInicial + 0.30;
                }
                else{
                 System.out.println("tamaño invalido");
                }
            }
            break;

        case 'B':
            if(tamaño == 1){
            precioFinal = precioInicial - 0.30;
            }
            else {
                if(tamaño == 2) {
                 precioFinal = precioInicial - 0.50;
                }
                else{
                 System.out.println("tamaño invalido");
                }
            }
            break;

        default:
            System.out.println("Tipo de uva invalido");
            break;
        }

        ganancia = precioFinal * kilos;
        System.out.println("El precio final por kilo es: " + precioFinal);
        System.out.println("La ganancia total es: " + ganancia);
        scanner.close();
    }
}
