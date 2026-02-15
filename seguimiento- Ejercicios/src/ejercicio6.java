import javax.swing.JOptionPane;

public class ejercicio6 {
    public static void main(String[] args){
     
        String fahrenheit = JOptionPane.showInputDialog(null, "Ingrese el valor en grados Fahrenheit");
        float fahrenheitFloat = Float.parseFloat(fahrenheit);
        JOptionPane.showMessageDialog(null, "El valor en grados Celsius es: " + String.format("%.2f", (fahrenheitFloat - 32) / 1.8));
        
    }
}
