import javax.swing.JOptionPane;

public class ejercicio8 {
    public static void main(String[] args) {
    
        String sueldo = JOptionPane.showInputDialog("Ingrese el sueldo base");
        String venta1 = JOptionPane.showInputDialog("Ingrese el valor de la primera venta");
        String venta2 = JOptionPane.showInputDialog("Ingrese el valor de la segunda venta");
        String venta3 = JOptionPane.showInputDialog("Ingrese el valor de la tercera venta");
        float sueldoFloat = Float.parseFloat(sueldo);
        float venta1Float = Float.parseFloat(venta1);
        float venta2Float = Float.parseFloat(venta2);
        float venta3Float = Float.parseFloat(venta3);
        JOptionPane.showMessageDialog(null, "El dinero que gana por concepto de comisiones es: " + String.format("%.2f", ((venta1Float * 0.10) + (venta2Float * 0.10) + (venta3Float * 0.10))) 
        + "\nEl dinero ganado en total es: " + String.format("%.2f", (sueldoFloat + ((venta1Float * 0.10) + (venta2Float * 0.10) + (venta3Float * 0.10)))));
    } 
}
