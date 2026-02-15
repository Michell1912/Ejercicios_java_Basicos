import javax.swing.JOptionPane;
public class ejercicio20
{
    public static void main(String[] args){

        String A = JOptionPane.showInputDialog("Ingrese el valor de A");
        String B = JOptionPane.showInputDialog("Ingrese el valor de B");
        String C = JOptionPane.showInputDialog("Ingrese el valor de C");
        float AFloat = Float.parseFloat(A);
        float BFloat = Float.parseFloat(B);
        float CFloat = Float.parseFloat(C);
        if ((AFloat*AFloat == BFloat*BFloat + CFloat*CFloat) 
        || (CFloat*CFloat == AFloat*AFloat + BFloat*BFloat)){
            JOptionPane.showMessageDialog(null, "Es triángulo rectángulo");
        } 
        else {
            if (((AFloat == BFloat) && (AFloat != CFloat)) || ((BFloat == CFloat) && (BFloat != AFloat)) 
                || ((CFloat == AFloat) && (CFloat != BFloat))){
                JOptionPane.showMessageDialog(null, "Es triángulo isósceles");
            } 
            else {
                if ((AFloat == BFloat) && (AFloat == CFloat) && (BFloat == CFloat)){
                    JOptionPane.showMessageDialog(null, "Es triángulo equilátero");
                } 
                else {
                    JOptionPane.showMessageDialog(null, "Es triángulo escaleno");
                }
            }
        }
    }
}
