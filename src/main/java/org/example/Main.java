package org.example;

import java.util.Scanner;
import org.example.modelo.Camping;
import org.example.modelo.Estadia;

public class Main {
    private static Scanner input = new Scanner(System.in);
    static Camping camping = new Camping();
    static Estadia estadia = new Estadia();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            System.out.print("Ingrese opción: ");
            opcion = Integer.parseInt(input.nextLine());

            switch (opcion) {
                case 1:
                    camping.registrarIngreso(estadia);
                    break;
                case 2:
                    camping.registrarEgreso(0);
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
        System.out.println("===== SISTEMA DE CAMPING =====");
        System.out.println("1 - Registrar ingreso");
        System.out.println("2 - Registrar egreso");
        System.out.println("3 - Listar alojamientos libres");
        System.out.println("4 - Listar alojamientos ocupados en una fecha");
        System.out.println("5 - Cantidad de personas alojadas en una fecha");
        System.out.println("6 - Monto ingresado por mes");
        System.out.println("7 - Promedio histórico de días de estadía");
        System.out.println("0 - Salir");
    }

}