package Tarea2_POO;

public class LibroMain {
    public static void main(String[] args) {
        // Instanciando objetos de tipo Libro
        Libro libro1 = new Libro("El principito", "Viaje por los planetas", 120,4);
        Libro libro2 = new Libro("Harry Potter", "La piedra filosofal", 340,7);
        Libro libro3 = new Libro("Cien años de soledad", "Realismo magico", 450,34);
        libro1.mostrarinformacion();
        libro2.mostrarpaginas();
        libro3.mostrarcantidad();


    }
}