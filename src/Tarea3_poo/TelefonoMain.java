package Tarea3_poo;

public class TelefonoMain {
    public static void main(String[] args) {
        //Crea un objeto, muestra su información, realiza una llamada y lo carga.

        // Se crea un objeto de tipo Telefono con valores iniciales
            Telefono miTelefono1 = new Telefono("motorola", "970038081", 50);
            Telefono miTelefono2 = new Telefono("xiomi", "978343436", 34);
            Telefono miTelefono3 = new Telefono("sansung", "989470876", 80);
            Telefono miTelefono4 = new Telefono("motorola", "966380857", 70);


            // Se muestra la información inicial del teléfono1
            miTelefono1.mostrarInfo();

            // Se realiza una llamada (disminuye la batería)
            miTelefono2.hacerLlamada();

            // Se muestra nuevamente la información actualizada
            miTelefono3.mostrarInfo();

            // Se carga el teléfono (restaura la batería al 100%)
            miTelefono4.cargarTelefono();

            // Se muestra la información final del teléfono
            miTelefono4.mostrarInfo();

    }

}
