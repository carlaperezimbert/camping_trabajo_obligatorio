package org.example;

import java.time.LocalDate;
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
        int opcion;
        do {
            mostrarMenu();
            System.out.print("Ingrese opción: ");
            opcion = Integer.parseInt(input.nextLine());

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

        Titular titular = new Titular(documento, nombre, telefono, esUruguayo, tarjeta);

        // Cantidad de personas
        System.out.print("Cantidad de personas: ");
        int cantidadPersonas = Integer.parseInt(input.nextLine());

        // Fechas
        System.out.print("Fecha de ingreso (AAAA-MM-DD): ");
        LocalDate fechaIngreso = LocalDate.parse(input.nextLine());

        System.out.print("Fecha de salida (AAAA-MM-DD): ");
        LocalDate fechaSalida = LocalDate.parse(input.nextLine());

        // Tipo de alojamiento
        System.out.println("1 - Cabaña");
        System.out.println("2 - Parcela");
        int opcion = Integer.parseInt(input.nextLine());

        Alojamiento alojamiento = null;

        if (opcion == 1) {

            System.out.print("Letra de la cabaña: ");
            String letra = input.nextLine();

            alojamiento = camping.buscarCabania(letra);

        } else {

            System.out.print("Número de parcela: ");
            int numero = Integer.parseInt(input.nextLine());

            alojamiento = camping.buscarParcela(numero);
        }

        if (alojamiento == null) {
            System.out.println("No existe ese alojamiento.");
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
        System.out.println("TITUALR: " + titular.getNombreCompleto() + " " + titular.getNumeroDocumento() + " " + titular.getNumeroTelefono() + " " + titular.getNumeroTarjetaCredito());
        System.out.println("ESTADIA: " + estadia.getFechaIngreso() + " " + estadia.getFechaSalida() + " " + estadia.getCantidadPersonas() + " " + alojamiento.getIdentificador());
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
        LocalDate fecha = LocalDate.parse(input.nextLine());
        camping.listarLibres(fecha);
    }

    public static void listarOcupadosEnFecha(Camping camping){
        System.out.print("Fecha a buscar (AAAA-MM-DD): ");
        LocalDate fecha = LocalDate.parse(input.nextLine());
        camping.listarOcupados(fecha);
    }

    public static void mostrarCantidadPersonasAlojadas(Camping camping){
        System.out.print("Fecha a buscar (AAAA-MM-DD): ");
        LocalDate fecha = LocalDate.parse(input.nextLine());
        int personas = camping.personasAlojadas(fecha);
        System.out.println("La cantidad de personas alojadas es: " +  personas);
    }

    public static void registrarEgreso(Camping camping){
        // Tipo de alojamiento
        System.out.println("1 - Cabaña");
        System.out.println("2 - Parcela");
        int opcion = Integer.parseInt(input.nextLine());

        Alojamiento alojamiento = null;

        if (opcion == 1) {

            System.out.print("Letra de la cabaña: ");
            String letra = input.nextLine();

            alojamiento = camping.buscarCabania(letra);

        } else {

            System.out.print("Número de parcela: ");
            int numero = Integer.parseInt(input.nextLine());

            alojamiento = camping.buscarParcela(numero);
        }

        if (alojamiento == null) {
            System.out.println("No existe ese alojamiento.");
            return;
        }

        camping.registrarEgreso(alojamiento);
        System.out.println("Egreso registrado correctamente.");
    }

    public static void mostrarMontoIngresadoPorMes(Camping camping){
        System.out.print("Año a buscar (AAAA): ");
        int anio = input.nextInt();
        System.out.print("Mes a buscar (MM): ");
        int mes = input.nextInt();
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
}