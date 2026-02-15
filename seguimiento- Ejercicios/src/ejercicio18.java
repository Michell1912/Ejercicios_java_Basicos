import javax.swing.JOptionPane;

public class ejercicio18 {
    public static void main(String[] args) {

        String base = JOptionPane.showInputDialog("Ingrese la base");
        String exponente = JOptionPane.showInputDialog("Ingrese la potencia");

        int baseInt = Integer.parseInt(base);
        int exponenteInt = Integer.parseInt(exponente);

        if (exponenteInt > 0){
            JOptionPane.showMessageDialog(null, "Potencia positiva" 
            + "\nResultado: " + Math.pow(baseInt, exponenteInt));
        }
        else {
            if (exponenteInt == 0){
                JOptionPane.showMessageDialog(null, "Potencia 0 " + "\nResultado: 1");
            } 
            else {
                double resultado = (1 / Math.pow(baseInt, -exponenteInt));
                JOptionPane.showMessageDialog(null, String.format("Potencia negativa\nResultado: %.6f", resultado));
            }
        }
    }
}
