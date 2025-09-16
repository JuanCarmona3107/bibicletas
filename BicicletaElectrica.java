package bicicletas;

import java.time.LocalDate;

public class BicicletaElectrica extends Bicicleta {

    private double capacidadBateria;
    private int nivelCargaActualPorcentaje;
    private int potenciaMotorWatts;
    private boolean asistenciaPedaleo;
    private double velocidadMaximaKmH;
    private boolean gpsIntegrado;
    private boolean bluetoothDisponible;

    public BicicletaElectrica(String marca, String modelo, double pesoKg, String tipoCuadro, int tamanoRuedaPulgadas,
                              String numeroSerie, int idInternoSistema, LocalDate fechaRegistro,
                              double capacidadBateria, int potenciaMotorWatts, double velocidadMaximaKmH) {
        super(marca, modelo, pesoKg, tipoCuadro, tamanoRuedaPulgadas, numeroSerie, idInternoSistema, fechaRegistro);
        this.capacidadBateria = capacidadBateria;
        this.nivelCargaActualPorcentaje = 100; // comienza cargada
        this.potenciaMotorWatts = potenciaMotorWatts;
        this.velocidadMaximaKmH = velocidadMaximaKmH;
        this.asistenciaPedaleo = true;
        this.gpsIntegrado = false;
        this.bluetoothDisponible = false;
    }

    public double calcularAutonomiaRestanteKm() {
        double autonomiaMaxima = capacidadBateria / 10.0;
        return (nivelCargaActualPorcentaje / 100.0) * autonomiaMaxima;
    }

    public void setNivelCargaActualPorcentaje(int carga){
        this.nivelCargaActualPorcentaje = carga;
    }
    public int getNivelCargaActualPorcentaje() {
        return nivelCargaActualPorcentaje;
    }
}