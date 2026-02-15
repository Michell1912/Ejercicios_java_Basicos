import javax.swing.JOptionPane;

public class ejercicio1 {
 public static void main(String[] args) {
       String nombre = JOptionPane.showInputDialog(null, "¿Como te llamas?");
       JOptionPane.showMessageDialog(null, "Hola " + nombre);
    }
}
