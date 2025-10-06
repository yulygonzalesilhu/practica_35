package Tarea2_POO;

public class Moto {


        // Atributos
        String marca;
        String modelo;
        int cilindrada;
        double precio;

        // Constructor vacío
        public Moto() {
        }

        // Constructor con parámetros
        public Moto(String marca, String modelo, int cilindrada, double precio) {
            this.marca = marca;
            this.modelo = modelo;
            this.cilindrada = cilindrada;
            this.precio = precio;
        }

        // Métodos
        public void mostrarInformacion() {
            System.out.println("Marca: " + marca);
            System.out.println("Modelo: " + modelo);
            System.out.println("Cilindraje: " + cilindrada + " cc");
            System.out.println("Precio: " + precio);

        }

        public void mostrarPrecio() {
            System.out.println("El precio de la moto " + marca + " " + modelo + " es " + precio);
        }

        public void mostrarCilindrada() {
            System.out.println("La moto " + marca + " tiene una cilindrada de " + cilindrada + " cc.");
        }
}

