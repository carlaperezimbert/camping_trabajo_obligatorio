package org.example.modelo;

public class Cabania extends Alojamiento{

    private String id;
    public Cabania(String id, int capacidadMaxima, double precioPorDia) {
        super(capacidadMaxima, precioPorDia);
        this.id = id;
    }

    @Override
    public String getIdentificador() {
        return id;
    }

    @Override
    public double calcularMonto(int cantidadPersonas, long cantidadDias) {
        double monto = cantidadDias * getPrecioPorDia();
        return monto;
    }
}
