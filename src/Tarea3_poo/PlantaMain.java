package Tarea3_poo;

public class PlantaMain {
    public static void main(String[] args) {
        // Se crea un objeto de tipo Planta
        Planta Planta1 = new Planta("Rosa", "Flor", 40);
        Planta Planta2 = new Planta("girasol", "Flor", 30);
        Planta Planta3 = new Planta("margarita", "Flor", 70);
        Planta Planta4 = new Planta("Rosa", "Flor", 20);

        // Se muestra la información inicial
        Planta1.mostrarInformacion();

        // Se expone la planta al sol
        Planta2.exponerAlSol();

        // Se riega la planta
        Planta3.regarPlanta();

        // Se muestra la información final
        Planta4.mostrarInformacion();
    }
}
