package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import org.example.modelo.*;

public class Main {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        Camping camping = new Camping();

        // Crear cabañas
        camping.agregarCabania(new Cabania("A", 4, 3500));
        camping.agregarCabania(new Cabania("B", 6, 5000));
        camping.agregarCabania(new Cabania("C", 4, 3500));
        camping.agregarCabania(new Cabania("D", 6, 5000));
        camping.agregarCabania(new Cabania("E", 6, 5000));

        // Crear parcelas
        camping.agregarParcela(new Parcela(1, 6, 800));
        camping.agregarParcela(new Parcela(2, 4, 700));
        camping.agregarParcela(new Parcela(3, 6, 800));
        camping.agregarParcela(new Parcela(4, 4, 700));
        camping.agregarParcela(new Parcela(5, 6, 800));

        // Desplegar Menu de opciones
        int opcion = -1;
        do {
            mostrarMenu();
            System.out.print("Ingrese opción: ");
            try {
                opcion = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número.");
            }

            switch (opcion) {
                case 1:
                    registrarIngreso(camping);
                    break;
                case 2:
                    registrarEgreso(camping);
                    break;
                case 3:
                    listarAlojamientosLibres(camping);
                    break;
                case 4:
                    listarOcupadosEnFecha(camping);
                    break;
                case 5:
                    mostrarCantidadPersonasAlojadas(camping);
                    break;
                case 6:
                    mostrarMontoIngresadoPorMes(camping);
                    break;
                case 7:
                    mostrarPromedioEstadias(camping);
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

            System.out.println();

        } while (opcion != 0);

        input.close();
    }

    public static void mostrarMenu() {
        System.out.println("===== BIENVENIDO AL SISTEMA DE CAMPING =====");
        System.out.println("1 - Registrar ingreso");
        System.out.println("2 - Registrar egreso");
        System.out.println("3 - Listar alojamientos libres");
        System.out.println("4 - Listar alojamientos ocupados en una fecha");
        System.out.println("5 - Cantidad de personas alojadas en una fecha");
        System.out.println("6 - Monto ingresado por mes");
        System.out.println("7 - Promedio histórico de días de estadía");
        System.out.println("0 - Salir");
    }

    public static int leerEntero() {
        while (true) {
            try {
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Debe ingresar un número: ");
            }
        }
    }

    public static LocalDate leerFecha() {
        while (true) {
            try {
                return LocalDate.parse(input.nextLine());
            } catch (DateTimeParseException e) {
                System.out.print("Fecha inválida. Ingrese AAAA-MM-DD: ");
            }
        }
    }

    public static void registrarIngreso(Camping camping) {

        // Datos del titular
        System.out.print("Documento: ");
        String documento = input.nextLine();

        System.out.print("Nombre: ");
        String nombre = input.nextLine();

        System.out.print("Teléfono: ");
        String telefono = input.nextLine();

        System.out.print("¿Es uruguayo? (S/N): ");
        String respuesta = input.nextLine();

        boolean esUruguayo = respuesta.equalsIgnoreCase("S");

        System.out.print("Tarjeta: ");
        String tarjeta = input.nextLine();

        Titular titular = new Titular(nombre, documento, telefono, esUruguayo, tarjeta);

        // Cantidad de personas
        System.out.print("Cantidad de personas: ");
        int cantidadPersonas = leerEntero();

        // Fechas
        System.out.print("Fecha de ingreso (AAAA-MM-DD): ");
        LocalDate fechaIngreso = leerFecha();

        System.out.print("Fecha de salida (AAAA-MM-DD): ");
        LocalDate fechaSalida = leerFecha();

        // Validamos que las fechas sean coherentes
        if (!fechaSalida.isAfter(fechaIngreso)) {
            System.out.println("La fecha de salida debe ser posterior a la fecha de ingreso.");
            return;
        }

        // Tipo de alojamiento
        Alojamiento alojamiento = null;
        alojamiento = elegirAlojamiento(camping);
        // Validamos que el alojamiento no venga null
        if (alojamiento == null) {
            System.out.println("No existe ese alojamiento.");
            return;
        }

        // Validamos que las personas no superen la capacidad máxima del alojamiento elegido
        if (cantidadPersonas > alojamiento.getCapacidadMaxima()) {
            System.out.println("La cantidad de personas supera la capacidad del alojamiento.");
            return;
        }

        //CREAR ESTADIA
        Estadia estadia = new Estadia(
                fechaIngreso,
                fechaSalida,
                cantidadPersonas,
                titular,
                alojamiento);

        //CALCULAR MONTO
        double monto = estadia.calcularMonto();

        //IMPRIMIR DATOS REGISTRADOS
        System.out.println("Los datos registrados fueron: ");
        System.out.println("TITUALR: " + "Nombre: " + titular.getNombreCompleto() + " Documento: " + titular.getNumeroDocumento() + " Teléfono: " + titular.getNumeroTelefono() + " Tarjeta: " + titular.getNumeroTarjetaCredito());
        System.out.println("ESTADIA: " + "Ingreso: " + estadia.getFechaIngreso() + " Salida: " + estadia.getFechaSalida() + " Personas: " + estadia.getCantidadPersonas() + " Alojamiento: " + alojamiento.getIdentificador());
        System.out.println("MONTO A PAGAR: $" + monto);

        //MENSAJE FINAL
        if (camping.registrarIngreso(estadia)) {
            System.out.println("Ingreso registrado correctamente.");
        } else {
            System.out.println("No fue posible registrar el ingreso.");
        }
    }

    public static void listarAlojamientosLibres(Camping camping){
        System.out.print("Fecha a buscar (AAAA-MM-DD): ");
        LocalDate fecha = leerFecha();
        camping.listarLibres(fecha);
    }

    public static void listarOcupadosEnFecha(Camping camping){
        System.out.print("Fecha a buscar (AAAA-MM-DD): ");
        LocalDate fecha = leerFecha();
        camping.listarOcupados(fecha);
    }

    public static void mostrarCantidadPersonasAlojadas(Camping camping){
        System.out.print("Fecha a buscar (AAAA-MM-DD): ");
        LocalDate fecha = leerFecha();
        int personas = camping.personasAlojadas(fecha);
        System.out.println("La cantidad de personas alojadas es: " +  personas);
    }

    public static void registrarEgreso(Camping camping){
        // Tipo de alojamiento
        Alojamiento alojamiento = null;
        alojamiento = elegirAlojamiento(camping);

        // Validamos que el alojamiento no venga vacío
        if (alojamiento == null) {
            System.out.println("No existe ese alojamiento.");
            return;
        }

        if (camping.registrarEgreso(alojamiento)) {
            System.out.println("Egreso registrado correctamente.");
        } else {
            System.out.println("Ese alojamiento no tiene una estadía activa.");
        }
    }

    public static void mostrarMontoIngresadoPorMes(Camping camping){
        System.out.print("Mes a buscar (MM): ");
        int mes = leerEntero();
        System.out.print("Año a buscar (AAAA): ");
        int anio = leerEntero();
        double monto = camping.montoIngresadoMes(mes, anio);
        System.out.println("El monto es: $" + monto);
    }

    public static void mostrarPromedioEstadias(Camping camping){
        double dias;
        // Tipo de alojamiento
        System.out.println("1 - Cabaña");
        System.out.println("2 - Parcela");
        int opcion = Integer.parseInt(input.nextLine());

        Alojamiento alojamiento = null;

        if (opcion == 1) {

            System.out.print("Letra de la cabaña: ");
            String letra = input.nextLine();

            alojamiento = camping.buscarCabania(letra);
            dias = camping.promedioDiasCabania();

        } else {

            System.out.print("Número de parcela: ");
            int numero = Integer.parseInt(input.nextLine());

            alojamiento = camping.buscarParcela(numero);
            dias = camping.promedioDiasParcela();
        }

        if (alojamiento == null) {
            System.out.println("No existe ese alojamiento.");
            return;
        }

        System.out.println("El promedio de días es: " + dias);

    }

    public static Alojamiento elegirAlojamiento(Camping camping){
        // Tipo de alojamiento
        //Alojamiento alojamiento = null;

        while(true){

            System.out.println("1 - Cabaña");
            System.out.println("2 - Parcela");
            int opcion = Integer.parseInt(input.nextLine());



            switch (opcion){
                case 1:
                    System.out.print("Letra de la cabaña: ");
                    String letra = input.nextLine();
                    return camping.buscarCabania(letra);
                    //break;
                case 2:
                    System.out.print("Número de parcela: ");
                    int numero = Integer.parseInt(input.nextLine());
                    return camping.buscarParcela(numero);
                    //break;
                default:
                    System.out.println("Elija una opción correcta.");
            }
        }

        //return alojamiento;
    }
}