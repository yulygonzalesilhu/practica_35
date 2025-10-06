package Tarea2_POO;

public class Gaseosa {
    String nombre;
    String marca;
    int precio;
    String sabor;

    public Gaseosa(String nombre, String marca, int precio, String sabor) {
        this.nombre = nombre;
        this.marca = marca;
        this.precio = precio;
        this.sabor = sabor;
    }



    public void mostrarinfo(){
        System.out.println("la gaseosa se llama" + nombre + "su marca es " + marca + "y su precio es; " + precio);

    }
    public void mostrarPrecio() {

        System.out.println("la gaseosa se llama"+nombre);
    }
    public void mostrarMarca(){
        System.out.println("la marca de la gaseosa es "+ marca);
    }
}


