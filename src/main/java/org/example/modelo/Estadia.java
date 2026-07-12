package org.example.modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Estadia {

    //ATRIBUTOS
    private LocalDate fechaIngreso;
    private LocalDate fechaSalida;
    private int cantidadPersonas;
    private double montoAPagar;
    private boolean activa;
    private Titular titular;
    private Alojamiento alojamiento;

    //CONSTRUCTOR

    public Estadia(LocalDate fechaIngreso, LocalDate fechaSalida,
                   int cantidadPersonas, Titular titular, Alojamiento alojamiento) {

        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = fechaSalida;
        this.cantidadPersonas = cantidadPersonas;
        this.titular = titular;
        this.alojamiento = alojamiento;

        this.montoAPagar = 0;
        this.activa = true;
    }

    //SELECTORES

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public double getMontoAPagar() {
        return montoAPagar;
    }

    public boolean isActiva() {
        return activa;
    }

    public Titular getTitular() {
        return titular;
    }

    public Alojamiento getAlojamiento() {
        return alojamiento;
    }

    //METODOS
    public long calcularCantidadDeDias(){
        return ChronoUnit.DAYS.between(fechaIngreso, fechaSalida);
    }

    public double calcularMonto(){
        montoAPagar = alojamiento.calcularMonto(cantidadPersonas, calcularCantidadDeDias());
        return montoAPagar;
    }

    public boolean estaActivaEnFecha(LocalDate fecha){
        return !fecha.isBefore(fechaIngreso) && fecha.isBefore(fechaSalida);
    }

    public void finalizar(){
        activa = false;
    }
}
