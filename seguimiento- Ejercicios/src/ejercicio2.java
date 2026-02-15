import javax.swing.JOptionPane;

public class ejercicio2 {
  public static void main(String[] arg){
    String nombre = JOptionPane.showInputDialog(null, "¿Como te llamas?");
    String edadTexto = JOptionPane.showInputDialog(null, "¿Cuantos años tienes?");
    int edad = Integer.parseInt(edadTexto);
    JOptionPane.showMessageDialog(null, "Hola" + nombre + ", en 10 años tendras " + (edad + 10) + "años");
    }

}
 