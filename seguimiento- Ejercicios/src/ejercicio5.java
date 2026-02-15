import javax.swing.JOptionPane;

public class ejercicio5 {
     public static void main(String[] args){
        
        String numero1 = JOptionPane.showInputDialog(null, "Ingrese el primer número");
        String numero2 = JOptionPane.showInputDialog("Ingrese el segundo número");
        float num1Float = Float.parseFloat(numero1);
        float num2Float = Float.parseFloat(numero2);
        JOptionPane.showMessageDialog(null, numero1 + " + " + numero2 + " = " + String.format("%.2f", (num1Float + num2Float)) 
        + "\n" + numero1 + " - " + numero2 + " = " + String.format("%.2f", (num1Float - num2Float)) + "\n" + numero1 + " * " + numero2 + " = " 
        + String.format("%.2f", (num1Float * num2Float)) + "\n" + numero1 + " / " + numero2 + " = " + String.format("%.2f", (num1Float / num2Float)));
    }
}

