package bicicletas;

import java.time.LocalDate;

public class BicicletaMecanica extends Bicicleta {

    private int numeroVelocidades;
    private String tipoFrenos;
    private boolean tienePortaequipaje;

    public BicicletaMecanica(String marca, String modelo, double pesoKg, String tipoCuadro, int tamanoRuedaPulgadas,
                             String numeroSerie, int idInternoSistema, LocalDate fechaRegistro,
                             int numeroVelocidades, String tipoFrenos, boolean tienePortaequipaje) {
        super(marca, modelo, pesoKg, tipoCuadro, tamanoRuedaPulgadas, numeroSerie, idInternoSistema, fechaRegistro);
        this.numeroVelocidades = numeroVelocidades;
        this.tipoFrenos = tipoFrenos;
        this.tienePortaequipaje = tienePortaequipaje;
    }

    public String descripcionTecnica() {
        return "Bicicleta mecánica con " + numeroVelocidades + " velocidades, frenos tipo "
                + tipoFrenos + (tienePortaequipaje ? ", incluye portaequipaje." : ".");
    }
}
