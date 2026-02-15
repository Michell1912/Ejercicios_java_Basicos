import javax.swing.JOptionPane;

public class ejercicio9 {
   public static void main(String[] args) throws Exception {
        String compraString = JOptionPane.showInputDialog("Ingrese el total de la compra");
        double totalCompra = Double.parseDouble(compraString);
        double descuento = (totalCompra * 0.15);
        double totalPagar = (totalCompra - descuento);
        JOptionPane.showInternalMessageDialog(null, "El descuento del 15% es: " + String.format("%.2f", descuento) + "\nEl total a pagar es: $" + String.format("%.2f", totalPagar));
    } 
}
