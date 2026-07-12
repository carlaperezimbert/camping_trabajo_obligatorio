package org.example.modelo;

import org.example.modelo.Alojamiento;

public class Parcela extends Alojamiento {

    private int id;
    public Parcela(int id, int capacidadMaxima, double precioPorDia) {
        super(capacidadMaxima, precioPorDia);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    @Override
    public String getIdentificador() {
        return String.valueOf(id);
    }

    @Override
    public double calcularMonto(int cantidadPersonas, long cantidadDias) {
        double monto = cantidadDias * cantidadPersonas * getPrecioPorDia();
        return monto;
    }
}
