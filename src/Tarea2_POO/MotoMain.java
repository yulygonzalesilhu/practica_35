package Tarea2_POO;

public class MotoMain {
    public static void main(String[] args) {
        // Instanciando objetos de tipo Moto
            Moto moto1 = new Moto("Yamaha", "FZ25", 250, 13500);
            Moto moto2 = new Moto("Honda", "CBR150R", 150, 15800);
            Moto moto3 = new Moto("Suzuki", "Gixxer", 155, 12500);

            // Llamando métodos
            moto1.mostrarInformacion();
            moto2.mostrarPrecio();
            moto3.mostrarCilindrada();

    }

}
