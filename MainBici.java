import bicicletas.*;
import java.time.LocalDate;

public class MainBici {
    public static void main(String[] args) {
        BicicletaElectrica eBike = new BicicletaElectrica(
                "Trek", "Powerfly", 22.5, "Aluminio", 29,
                "E123", 1, LocalDate.now(), 500.0, 250, 25.0
        );

        BicicletaMecanica mBike = new BicicletaMecanica(
                "Giant", "Escape", 12.0, "Acero", 27,
                "M456", 2, LocalDate.now(), 21, "Disco", true
        );

        eBike.mostrarEstado();
        mBike.mostrarEstado();

        System.out.println("Autonomía restante e-bike: " + eBike.calcularAutonomiaRestanteKm() + " km");
        System.out.println("Descripción técnica m-bike: " + mBike.descripcionTecnica());

        mBike.setEstadoActual("En mantenimiento");
        mBike.mostrarEstado();
        mBike.registrarMantenimiento(LocalDate.now());
        mBike.mostrarEstado();
    }
}