import javax.swing.JOptionPane;

public class ejercicio24
{
    public static void main(String[] args){

        String alumnos = JOptionPane.showInputDialog("Ingrese la cantidad de alumnos que irán al viaje");
        float pagar, total;
        int alumnosInt = Integer.parseInt(alumnos);

        if (alumnosInt >= 100){
         pagar = 65;
         total = alumnosInt * 65;
            JOptionPane.showMessageDialog(null, "El total a pagar es: " + total);
        } 
        else {
            if (alumnosInt >= 50){
                pagar = 70;
                total = alumnosInt * 70;
                JOptionPane.showMessageDialog(null, "El total a pagar es: " + total + " euros");
            } 
            else {
                if (alumnosInt >= 30){
                    pagar = 95;
                    total = alumnosInt * 95;
                    JOptionPane.showMessageDialog(null, "El total a pagar es: " + total + " euros");
                } 
                else {
                    total = 4000;
                    pagar = 4000 / alumnosInt;
                    JOptionPane.showMessageDialog(null, "Cada alumno debe pagar: " + pagar + " euros");
                }
            }
        }
    }
}