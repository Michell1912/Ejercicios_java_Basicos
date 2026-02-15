import javax.swing.JOptionPane;

public class ejercicio4 {
  public static void main(String[] args){
    
        String cateto1 = JOptionPane.showInputDialog("Ingresa la medida del primer cateto");
        String cateto2 = JOptionPane.showInputDialog("Ingresa la medida del segundo cateto");
        float cateto1Float = Float.parseFloat(cateto1);
        float cateto2Float = Float.parseFloat(cateto2);
        double hipotenusa = Math.sqrt((cateto1Float * cateto1Float) + (cateto2Float * cateto2Float));
        JOptionPane.showMessageDialog(null, "La hipotenusa es: " + String.format("%.2f", hipotenusa));
    }
}
