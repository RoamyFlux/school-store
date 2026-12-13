// Menú principal de la tienda escolar.

import java.util.Scanner;

public class Main {
    public static void main(String [] args) {
        Scanner key = new Scanner(System.in);

        int opcion, cantidadProductos;

        // Estas banderas indican si ya hay productos y ventas capturadas.
        boolean productosRegistrados = false;
        boolean ventasCapturadas = false;

        String[] dias = {
            "Lunes", "Martes", "Miercoles",
            "Jueves", "Viernes"
        };

        // Pide la cantidad hasta que sea de al menos tres productos.
        do {
            System.out.println("Ingresa la cantidad de productos diferentes que vende la tienda:");
            cantidadProductos = key.nextInt();

            if (cantidadProductos < 3) {
                System.out.println("Como minimo deben ser 3 productos a registrar.");
            }

        } while (cantidadProductos < 3);

        String[] nombres = new String[cantidadProductos];
        double[] precios = new double[cantidadProductos];
        // En la matriz, cada fila es un producto y cada columna es un día.
        int[][] ventas = new int[cantidadProductos][dias.length];

        // Repite el menú hasta que se elige la opción 0.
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
                    System.out.println("Saliendo del programa...");
                    break;

                case 1:
                    Registro.registrarProductos(key, nombres, precios);

                    productosRegistrados = true;
                    // Al registrar otra vez, toca volver a capturar las ventas.
                    ventasCapturadas = false;
                    break;

                case 2:

                    if (productosRegistrados) {
                        Registro.capturarVentas(key, nombres, dias, ventas);
                        ventasCapturadas = true;
                    } else {
                        System.out.println("Primero debes registrar los productos");
                    }
                    break;

                case 3:

                    Reportes.tablaVentas(nombres, ventas, dias, ventasCapturadas);
                    break;

                case 4:

                    Reportes.reporteVentas(nombres, precios, ventas, dias, ventasCapturadas);
                    break;

                case 5:

                    Reportes.unidadesVendidasPorDia(nombres, ventas, dias, ventasCapturadas);
                    break;

                case 6:

                    Reportes.productoYDiaMasVentas(nombres, ventas, dias, ventasCapturadas);
                    break;
                case 7:

                    Reportes.ingresoTotalClasificacion(precios, ventas, ventasCapturadas);
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;

            }

        } while (opcion != 0);
    }
}