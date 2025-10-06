package Tarea2_POO;

public class Libro {
    String nombre;
    String titulo;
    int paginas;
    int cantidad;


    public Libro (){
    }


    public Libro (String nombre,String titulo, int paginas,int cantidad) {
        this.nombre = nombre;
        this.titulo = titulo;
        this.paginas = paginas;
        this.cantidad = cantidad;

    }

    // creando los metodos de la clase libros

     public void mostrarinformacion(){
        System.out.println(" El  Nombre del libro es " +nombre+ " tiene un titulo"+titulo+ " contienes  pagias"+paginas);
    }
    public void mostrarpaginas(){
        System.out.println("EL libro "+nombre+ " tiene "+ paginas+ "paginas");
    }
     public void mostrarcantidad(){
        System.out.println( " la imagen del libro");
    }























}

