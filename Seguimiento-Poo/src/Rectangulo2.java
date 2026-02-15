public class Rectangulo2 {
    //Atributos
    private float ancho;
    private float alto;
    
    //Método constructor
    public Rectangulo2(float ancho, float alto){
        this.ancho = ancho;
        this.alto = alto;
    }

    //Métodos
    public float calcularArea(){
        return ancho * alto;
    }

    public float calcularPerimetro(){
        return (ancho + alto) * 2;
    }

    public static void main(String[] args)
    {
        Rectangulo2 rectangulo1 = new Rectangulo2(4.5f, 2.0f);
        Rectangulo2 rectangulo2 = new Rectangulo2(3.0f, 5.5f);

        System.out.println("Rectángulo 1:");
        System.out.println("Área: " + rectangulo1.calcularArea());
        System.out.println("Perímetro: " + rectangulo1.calcularPerimetro());
        System.out.println();
        System.out.println("Rectángulo 2:");
        System.out.println("Área: " + rectangulo2.calcularArea());
        System.out.println("Perímetro: " + rectangulo2.calcularPerimetro());
    }
}
