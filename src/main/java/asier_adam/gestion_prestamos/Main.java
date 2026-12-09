package asier_adam.gestion_prestamos;

import asier_adam.gestion_prestamos.dao.PrestamoBDImplementation;
import asier_adam.gestion_prestamos.model.Material;
import asier_adam.gestion_prestamos.model.Prestamo;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        PrestamoBDImplementation dao = PrestamoBDImplementation.getInstance();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- GESTIÓN DE PRÉSTAMOS ---");
            System.out.println("1. Registrar material");
            System.out.println("2. Prestar material");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombreNuevo = sc.nextLine().trim();
                    System.out.print("Stock: ");
                    try {
                        int stock = Integer.parseInt(sc.nextLine().trim());

                        Material nuevo = new Material();
                        nuevo.setNombre(nombreNuevo);
                        nuevo.setStock(stock);

                        if (dao.registrarMaterial(nuevo)) {
                            System.out.println("Material registrado con id " + nuevo.getId());
                        } else {
                            System.out.println("No se pudo registrar el material.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("El stock debe ser un número entero.");
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Id del material: ");
                        int materialId = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Solicitante: ");
                        String solicitante = sc.nextLine().trim();
                        System.out.print("Días de préstamo: ");
                        int dias = Integer.parseInt(sc.nextLine().trim());

                        Prestamo prestamo = dao.prestar(materialId, solicitante, dias);
                        if (prestamo != null) {
                            System.out.println("Préstamo registrado -> id: " + prestamo.getId()
                                    + ", material: " + prestamo.getMaterialNombre()
                                    + ", solicitante: " + prestamo.getSolicitante()
                                    + ", fecha límite: " + prestamo.getFechaLimite());
                        } else {
                            System.out.println("No se pudo realizar el préstamo.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("El id y los días deben ser números enteros.");
                    }
                    break;

                case 0:
                    System.out.println("¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        } while (opcion != 0);

        sc.close();
    }
}