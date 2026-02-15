import javax.swing.JOptionPane;

public class ejercicio10 {
   public static void main(String[] args){
    
        String nota1 = JOptionPane.showInputDialog("Ingrese la nota 1 de seguimiento");
        String nota2 = JOptionPane.showInputDialog("Ingrese la nota 2 de seguimiento");
        String nota3 = JOptionPane.showInputDialog("Ingrese la nota 3 de seguimiento");
        float nota1Float = Float.parseFloat(nota1);
        float nota2Float = Float.parseFloat(nota2);
        float nota3Float = Float.parseFloat(nota3);
        String examen = JOptionPane.showInputDialog("Ingrese la nota del exámen final");
        String trabajo = JOptionPane.showInputDialog("Ingrese la nota del trabajo final");
        float examenFloat = Float.parseFloat(examen);
        float trabajoFloat = Float.parseFloat(trabajo);
        JOptionPane.showMessageDialog(null, String.format("Su nota final es: %.1f", + (((nota1Float + nota2Float + nota3Float) / 3) * 0.55 
        + (examenFloat * 0.30) + (trabajoFloat * 0.15))));
    }
}
