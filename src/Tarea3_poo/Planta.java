package Tarea3_poo;

public class Planta {
     //Clase Planta
    //Representa una planta con sus características y acciones de cuidado.
     //Ejercicio 2 del Taller de Programación Distribuida 2025.

           // Atributos
        String nombre;
        String tipo;
        int nivelAgua;

        // Constructor


        public Planta(String nombre, String tipo, int nivelAgua) {
            this.nombre = nombre;
            this.tipo = tipo;
            this.nivelAgua = nivelAgua;
        }

        // Métodos


         //Metodo que simula regar la planta.
         //Aumenta el nivel de agua en 10 unidades, sin superar 100%.

        public void regarPlanta() {
            nivelAgua += 10;
            if (nivelAgua > 100) nivelAgua = 100;
            System.out.println(" rega la planta'" + nombre + "'. Nivel de agua: " + nivelAgua + "%");
        }


         // Metodo que simula exponer la planta al sol.
         // Disminuye el nivel de agua en 15 unidades, sin bajar de 0%.

        public void exponerAlSol() {
            nivelAgua -= 15;
            if (nivelAgua < 0) nivelAgua = 0;
            System.out.println("La planta '" + nombre + "' ha estado al sol. Nivel de agua es " + nivelAgua + "%");
        }


        //Muestra la información actual

        public void mostrarInformacion() {
            System.out.println(" información de la Planta ");
            System.out.println("nombre" + nombre);
            System.out.println("tipo " + tipo);
            System.out.println("nivel de agua " + nivelAgua + "%");

        }

}
