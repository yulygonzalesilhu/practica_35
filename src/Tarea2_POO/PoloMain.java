package Tarea2_POO;

public class PoloMain {
    public static void main(String[] args) {
        // Instanciando objetos de tipo Polo
        Polo polo1 = new Polo("Nike", "Negro", "M", 89.90);
        Polo polo2 = new Polo("Adidas", "Blanco", "L", 79.50);
        Polo polo3 = new Polo("Puma", "Rojo", "S", 69.00);

        // Llamando métodos
        polo1.mostrarInformacion();
        polo2.mostrarPrecio();
        polo3.mostrarColor();


    }
}
