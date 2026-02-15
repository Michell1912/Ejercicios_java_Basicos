import java.util.Random;
import javax.swing.JOptionPane;

public class ejercicio28
{
    public static void main(String[] args){

        Random random = new Random();
        int numeroSecreto = random.nextInt(100) + 1;
        int intentos = 10;
        boolean adivinado = false;

        while (intentos > 0 && !adivinado){
            String numero = JOptionPane.showInputDialog("Adivina el número (1-100)" + "\nTe quedan " + intentos + " intentos" + "\nIngresa un número");
            int numeroInt = Integer.parseInt(numero);
            if (numeroInt == numeroSecreto){
                JOptionPane.showMessageDialog(null, "Correcto");
                adivinado = true;
            }
            else {
                if (numeroInt < numeroSecreto){
                    JOptionPane.showMessageDialog(null, "El número debe ser mayor");
                } 
                else {
                    JOptionPane.showMessageDialog(null, "El número debe ser menor");
                }
                intentos--;
            }   
        }

        if (!adivinado){
            JOptionPane.showMessageDialog(null, "Ya no te quedan más intentos." + "\nEl número era: " + numeroSecreto);
        }  
    }
}
