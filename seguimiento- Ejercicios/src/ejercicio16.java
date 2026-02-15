import javax.swing.JOptionPane;

public class ejercicio16 {
       public static void main(String[] args) {
     
        String numero = JOptionPane.showInputDialog("Ingrese el número");
        int numeroInt = Integer.parseInt(numero);
        if (numeroInt % 2 == 0){
            JOptionPane.showMessageDialog(null, "El número es par");
        }
        else {
            JOptionPane.showMessageDialog(null, "El número es impar");
        }
    }
}
