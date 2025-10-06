package Tarea2_POO;

public class Polo {

        // Atributos
        String marca;
        String color;
        String talla;
        double precio;


        // Constructor con parámetros
        public Polo(String marca, String color, String talla, double precio) {
            this.marca = marca;
            this.color = color;
            this.talla = talla;
            this.precio = precio;
        }

        // Métodos
        public void mostrarInformacion() {
            System.out.println(" Marca: " + marca);
            System.out.println("Color: " + color);
            System.out.println("Talla: " + talla);
            System.out.println("Precio: " + precio);

        }

        public void mostrarPrecio() {
            System.out.println("El precio del polo de marca " + marca + " es: S/" + precio);
        }

        public void mostrarColor() {
            System.out.println("El polo de marca " + marca + " es de color " + color);
        }
}


