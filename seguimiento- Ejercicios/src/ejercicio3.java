import javax.swing.JOptionPane;

public class ejercicio3 {
    public static void main(String[] args) throws Exception {

        String base  = JOptionPane.showInputDialog(null, "¿ingrese la base del rectangulo?");
        String altura  = JOptionPane.showInputDialog(null, "¿ingrese la altura del rectangulo?");
        double baseValue = Double.parseDouble(base);
        double alturaValue = Double.parseDouble(altura);
        double perimetro = baseValue * 2 + alturaValue * 2;
        double area = baseValue * alturaValue;
        JOptionPane.showMessageDialog(null, "El perimetro del rectangulo es: " + String.format("%.2f", perimetro));
        JOptionPane.showMessageDialog(null, "El area del rectangulo es: " + String.format("%.2f", area)); 
    }
}

