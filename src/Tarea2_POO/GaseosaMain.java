package Tarea2_POO;

public class GaseosaMain {
    public static void main(String[] args) {

        //instanciando
Gaseosa gaseosa1= new Gaseosa("inca kola"," inka kola",3,"hirva luisa");
Gaseosa gaseosa2 = new Gaseosa("coca_cola","coca",4,"cola");
Gaseosa gaseosa3 = new Gaseosa("pepsi light","pepsi",2,"cola");

// llamar metodos
        gaseosa1.mostrarinfo();
        gaseosa2.mostrarPrecio();
        gaseosa3.mostrarMarca();

    }
}
