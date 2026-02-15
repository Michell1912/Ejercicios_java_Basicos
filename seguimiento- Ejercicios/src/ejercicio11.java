import javax.swing.JOptionPane;

public class ejercicio11 {
   public static void main(String[] args) {
     double x1 = Double.parseDouble(JOptionPane.showInputDialog(null, "ingrese x1: "));
     double y1 = Double.parseDouble(JOptionPane.showInputDialog(null, "ingrese y1: "));
     double x2 = Double.parseDouble(JOptionPane.showInputDialog(null, "ingrese x2: "));
     double y2 = Double.parseDouble(JOptionPane.showInputDialog(null, "ingrese y2: "));
     double distancia = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
     JOptionPane.showInternalMessageDialog(null, "la distancia entr los puntos es: " + String.format("%.2f", distancia));
    }
     
}
