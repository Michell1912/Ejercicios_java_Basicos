public class Libro4 {
    //Atributos
    private String titulo;
    private String autor;
    private int yearPublicacion;

    //Método constructor
    public Libro4(String titulo, String autor, int yearPublicacion){
        this.titulo = titulo;
        this.autor = autor;
        this.yearPublicacion = yearPublicacion;
    }

    //Métodos
    public String mostrarInformacion(){
        return "Título: " + titulo + "\nAutor: " + autor + "\nAño de publicación: " + yearPublicacion;
    }

    public void modificarYear(int nuevoYear){
        this.yearPublicacion = nuevoYear;
    }

    public static void main(String[] args){
        Libro4 libro1 = new Libro4("Cien años de soledad", "Gabriel García Márquez", 1967);
        Libro4 libro2 = new Libro4("Don Quijote", "Miguel de Cervantes", 1605);

        System.out.println("Libro 1:\n" + libro1.mostrarInformacion());
        System.out.println();
        System.out.println("Libro 2:\n" + libro2.mostrarInformacion());

        libro2.modificarYear(2005);
        System.out.println();
        System.out.println("Después de modificar el año del Libro 2:\n" + libro2.mostrarInformacion());
    }
}
