import javax.swing.JOptionPane;

public class ejercicio12 {
     public static void main(String[] args){
      String a = JOptionPane.showInputDialog("Ingrese el valor de A");
      String b = JOptionPane.showInputDialog("Ingrese el valor de B");
      int aInt = Integer.parseInt(a);
      int bInt = Integer.parseInt(b);
      int aux = bInt;
      bInt = aInt;
      aInt = aux;
      JOptionPane.showMessageDialog(null, "El valor de A (intercambiado) es: " + aInt + "\nEl valor de B (intercambiado) es: " + bInt);
    }
}