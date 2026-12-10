// Aqui irá todo el codigo de los menús

import java.util.Scanner;

public class Main {
    public static void main(String [] args) {
        Scanner key = new Scanner(System.in);

        int opcion, cantidadProductos;

        boolean productosRegistrados = false;
        boolean ventasCapturadas = false;

        String[] dias = {
            "Lunes", "Martes", "Miercoles",
            "Jueves", "Viernes"
        };

        do {
            System.out.println("Ingresa la cantidad de productos diferentes que vende la tienda:");
            cantidadProductos = key.nextInt();

            if (cantidadProductos < 3) {
                System.out.println("Como minimo deben ser 3 productos a registrar.");
            }

        } while (cantidadProductos < 3);

        String[] nombres = new String[cantidadProductos];
        double[] precios = new double[cantidadProductos];
        int[][] ventas = new int[cantidadProductos][dias.length];

        do {
            System.out.println("--- Menu ---");

            System.out.println("[1] Registrar productos");
            System.out.println("[2] Capturar ventas");
            System.out.println("[3] Mostrar tabla de ventas");
            System.out.println("[4] Reporte por producto");
            System.out.println("[5] Unidades vendidas por dia");
            System.out.println("[6] Producto y dia con mas ventas");
            System.out.println("[7] Ingreso total y clasificacion");
            System.out.println("[0] Salir");

            System.out.println("Seleccione una opcion: ");
            opcion = key.nextInt();

            switch (opcion) {
                case 0:
                    break;


                case 1:
                    key.nextLine(); // Limpiar el búfer

                    for (int i = 0; i < nombres.length; i++) {

                        System.out.println("Ingresa nombre del producto #" + (i + 1) + ":");
                        nombres[i] = key.nextLine();

                        do {
                            System.out.println("Ingresa el precio de: " + nombres[i] + ":");
                            precios[i] = key.nextDouble();
                            if (precios[i] <= 0) {
                                System.out.println("El precio debe ser mayor a 0.");
                            }
                        } while (precios[i] <= 0);

                        key.nextLine();
                    }

                    productosRegistrados = true;
                    ventasCapturadas = false;

                    System.out.println("Productos registrados correctamente");
                    break;


                case 2:
                    if (productosRegistrados == true) {

                        for (int i = 0; i < nombres.length; i++) {
                            for (int j = 0; j < dias.length; j++) {
                                do {
                                    System.out.println("Ingrese las ventas de " + nombres[i] + ", dia " + dias[j]);
                                    ventas[i][j] = key.nextInt();

                                    if (ventas[i][j] < 0) {
                                        System.out.println("Las unidades no pueden ser negativas");
                                    }

                                } while (ventas[i][j] < 0);
                            }
                        }
                        
                        ventasCapturadas = true;
                        System.out.println("Ventas capturadas correctamente.");

                    } else {
                        System.out.println("Primero debes registrar los productos.");
                    }
                    break;


                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;

            }

        } while (opcion != 0);
    }
}