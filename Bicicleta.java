package bicicletas;

import java.time.LocalDate;

public class Bicicleta {
    private String marca;
    private String modelo;
    private double pesoKg;
    private String tipoCuadro;
    private int tamanoRuedaPulgadas;
    private double kilometrajeTotalKm;
    private LocalDate fechaUltimoMantenimiento;
    private boolean necesitaServicio;
    private String estadoActual;
    private String numeroSerie;
    private int idInternoSistema;
    private LocalDate fechaRegistro;

    public Bicicleta(String marca, String modelo, double pesoKg, String tipoCuadro, int tamanoRuedaPulgadas,
                     String numeroSerie, int idInternoSistema, LocalDate fechaRegistro) {
        this.marca = marca;
        this.modelo = modelo;
        this.pesoKg = pesoKg;
        this.tipoCuadro = tipoCuadro;
        this.tamanoRuedaPulgadas = tamanoRuedaPulgadas;
        this.numeroSerie = numeroSerie;
        this.idInternoSistema = idInternoSistema;
        this.fechaRegistro = fechaRegistro;
        this.estadoActual = "Disponible";
        this.necesitaServicio = false;
        this.kilometrajeTotalKm = 0.0;
    }

    public void mostrarEstado() {
        System.out.println("Bicicleta " + modelo + " - Estado: " + estadoActual);
    }

    public void registrarMantenimiento(LocalDate fecha) {
        this.fechaUltimoMantenimiento = fecha;
        this.necesitaServicio = false;
        this.estadoActual = "Disponible";
        System.out.println("Mantenimiento realizado el " + fecha);
    }

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public double getPesoKg() { return pesoKg; }
    public String getTipoCuadro() { return tipoCuadro; }
    public int getTamanoRuedaPulgadas() { return tamanoRuedaPulgadas; }
    public double getKilometrajeTotalKm() { return kilometrajeTotalKm; }
    public String getEstadoActual() { return estadoActual; }
    public String getNumeroSerie() { return numeroSerie; }
    public int getIdInternoSistema() { return idInternoSistema; }

    public void setEstadoActual(String estado) { this.estadoActual = estado; }
    public void addKilometros(double km) { this.kilometrajeTotalKm += km; }
}
