import javax.swing.JOptionPane;

public class ejercicio30{
    public static void main(String[] args){

        int mayores = 0, menores = 0, iguales = 0;
        String cantidad = JOptionPane.showInputDialog("Ingrese la cantidad de números");
        int cantidadInt = Integer.parseInt(cantidad);

        for (int i = 0; i < cantidadInt; i++){
            String numero = JOptionPane.showInputDialog("Ingrese el número");
            int numeroInt = Integer.parseInt(numero);
            if (numeroInt > 0){
                mayores++;
            } 
            else {
                if (numeroInt < 0){
                    menores++;
                }
                 else {
                    iguales++;
                }
            }
        }            
        JOptionPane.showMessageDialog(null, "Mayores que 0: " + mayores + "\nMenores que 0: " + menores + "\nIguales a 0: " + iguales);
    }
}
