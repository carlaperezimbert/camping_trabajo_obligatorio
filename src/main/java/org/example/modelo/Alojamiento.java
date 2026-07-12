package org.example.modelo;

public abstract  class Alojamiento {

    //ATRIBUTOS
    private int capacidadMaxima;
    private double precioPorDia;

    //CONSTRUCTOR


    public Alojamiento(int capacidadMaxima, double precioPorDia) {
        this.capacidadMaxima = capacidadMaxima;
        this.precioPorDia = precioPorDia;
    }

    //SELECTORES
    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public double getPrecioPorDia() {
        return precioPorDia;
    }

    //METODOS
    public abstract String getIdentificador();

    public abstract double calcularMonto(int cantidadPersonas, long cantidadDias);
}
