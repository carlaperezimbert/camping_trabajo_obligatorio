package org.example.modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class Camping {

    private ArrayList<Cabania> cabanias;
    private ArrayList<Parcela> parcelas;
    private ArrayList<Estadia> estadias;

    public Camping() {
        this.cabanias = new ArrayList<>();
        this.parcelas = new ArrayList<>();
        this.estadias = new ArrayList<>();
    }

    public void agregarCabania(Cabania cabania) {
        cabanias.add(cabania);
    }

    public void agregarParcela(Parcela parcela) {
        parcelas.add(parcela);
    }

    public boolean registrarIngreso(Estadia estadia) {
        Alojamiento alojamiento = estadia.getAlojamiento();

        if (estadia.getCantidadPersonas() > alojamiento.getCapacidadMaxima()) {
            return false;
        }

        if (!alojamientoDisponible(alojamiento, estadia.getFechaIngreso(), estadia.getFechaSalida())) {
            return false;
        }

        estadia.calcularMonto();
        estadias.add(estadia);
        return true;
    }

    public boolean registrarEgreso(Alojamiento alojamiento) {
        for (Estadia e : estadias) {
            if (e.getAlojamiento().equals(alojamiento) && e.isActiva()) {
                e.finalizar();
                return true;
            }
        }
        return false;
    }

    public boolean alojamientoDisponible(Alojamiento alojamiento, LocalDate ingreso, LocalDate salida) {
        for (Estadia e : estadias) {
            if (e.getAlojamiento().equals(alojamiento) && e.isActiva()) {
                if (fechasSeSuperponen(ingreso, salida, e.getFechaIngreso(), e.getFechaSalida())) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean fechasSeSuperponen(LocalDate ingreso1, LocalDate salida1,
                                       LocalDate ingreso2, LocalDate salida2) {
        return ingreso1.isBefore(salida2) && salida1.isAfter(ingreso2);
    }

    public void listarLibres(LocalDate fecha) {
        System.out.println("CABAÑAS LIBRES:");
        for (Cabania c : cabanias) {
            if (estaLibreEnFecha(c, fecha)) {
                System.out.println("Cabaña " + c.getIdentificador());
            }
        }

        System.out.println("PARCELAS LIBRES:");
        for (Parcela p : parcelas) {
            if (estaLibreEnFecha(p, fecha)) {
                System.out.println("Parcela " + p.getIdentificador());
            }
        }
    }

    public void listarOcupados(LocalDate fecha) {
        System.out.println("ALOJAMIENTOS OCUPADOS EN " + fecha + ":");
        for (Estadia e : estadias) {
            if (e.isActiva() && e.estaActivaEnFecha(fecha)) {
                System.out.println(
                        e.getAlojamiento().getIdentificador() + " - " +
                                e.getTitular().getNombreCompleto()
                );
            }
        }
    }

    public int personasAlojadas(LocalDate fecha) {
        int total = 0;

        for (Estadia e : estadias) {
            if (e.isActiva() && e.estaActivaEnFecha(fecha)) {
                total += e.getCantidadPersonas();
            }
        }

        return total;
    }

    public double montoIngresadoMes(int mes, int anio) {
        double total = 0;

        for (Estadia e : estadias) {
            if (e.getFechaIngreso().getMonthValue() == mes &&
                    e.getFechaIngreso().getYear() == anio) {
                total += e.getMontoAPagar();
            }
        }

        return total;
    }

    public double promedioDiasCabania() {
        int cantidad = 0;
        long totalDias = 0;

        for (Estadia e : estadias) {
            if (e.getAlojamiento() instanceof Cabania) {
                totalDias += e.calcularCantidadDeDias();
                cantidad++;
            }
        }

        if (cantidad == 0) {
            return 0;
        }

        return (double) totalDias / cantidad;
    }

    public double promedioDiasParcela() {
        int cantidad = 0;
        long totalDias = 0;

        for (Estadia e : estadias) {
            if (e.getAlojamiento() instanceof Parcela) {
                totalDias += e.calcularCantidadDeDias();
                cantidad++;
            }
        }

        if (cantidad == 0) {
            return 0;
        }

        return (double) totalDias / cantidad;
    }

    private boolean estaLibreEnFecha(Alojamiento alojamiento, LocalDate fecha) {
        for (Estadia e : estadias) {
            if (e.isActiva() &&
                    e.getAlojamiento().equals(alojamiento) &&
                    e.estaActivaEnFecha(fecha)) {
                return false;
            }
        }
        return true;
    }

    public Cabania buscarCabania(String letra) {
        for (Cabania c : cabanias) {
            if (c.getIdentificador().equalsIgnoreCase(letra)) {
                return c;
            }
        }
        return null;
    }

    public Parcela buscarParcela(int numero) {
        for (Parcela p : parcelas) {
            if (p.getId() == numero) {
                return p;
            }
        }
        return null;
    }

    public ArrayList<Cabania> getCabanias() {
        return cabanias;
    }

    public ArrayList<Parcela> getParcelas() {
        return parcelas;
    }

    public ArrayList<Estadia> getEstadias() {
        return estadias;
    }


}
