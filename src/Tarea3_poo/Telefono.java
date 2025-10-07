package Tarea3_poo;

public class Telefono {
    //Clase Telefono
    //  Atributos
    // Marca del teléfono (por ejemplo: Samsung, Motorola, etc.) */
    String marca;
    //Número telefonico asignado al dispositivo
    String numero;
    // nivel actual de batería del teléfono (en porcentaje del 0% al 100%)
    int nivelBateria;

    //  Constructor

    public Telefono(String marca, String numero, int nivelBateria) {
        this.marca = marca;
        this.numero = numero;
        this.nivelBateria = nivelBateria;
    }

    // Métodos

     //Metodo que simula realizar una llamada telefónica.
     // Cada vez que se hace una llamada, el nivel de batería disminuye en un 10%.
     //Si la batería está agotada, no se permite realizar la llamada.

    public void hacerLlamada() {
        if (nivelBateria > 0) {
            System.out.println(" llamando con" + numero + "...");
            nivelBateria -= 10;
            if (nivelBateria < 0) {
                nivelBateria = 0;
            }
            System.out.println(" nivel de bateria " + nivelBateria + "%");
        } else {
            System.out.println("la  bateria se ha agotado , no se ba a realizar la llamada");
        }
    }

    //Método que simula la carga del teléfono.
     // Al ejecutarlo, el nivel de batería se restablece al 100%.

    public void cargarTelefono() {
        nivelBateria = 100;
        System.out.println(" Teléfono cargando.");
    }


     //Metodo que muestra la información general del teléfono:
     //marca, número y nivel actual de batería.

    public void mostrarInfo() {
        System.out.println(" Información del Teléfono ");
        System.out.println("Marca " + marca);
        System.out.println("Número" + numero);
        System.out.println("Nivel de bateria " + nivelBateria + "%");

    }

}
