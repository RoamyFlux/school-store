// Menú principal de la tienda escolar.

import java.util.Scanner;

public class Main {
    // Aquí empieza el programa cuando ejecutas Main.
    public static void main(String [] args) {
        // Scanner lee lo que escribes en el teclado.
        Scanner key = new Scanner(System.in);

        // Guarda la opción elegida y el número de productos.
        int opcion, cantidadProductos;

        // Estas banderas indican si ya hay productos y ventas capturadas.
        boolean productosRegistrados = false;
        boolean ventasCapturadas = false;

        // Los días se guardan en orden, de lunes a viernes.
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

        // El nombre y el precio de un producto usan la misma posición.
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
            // nextInt lee la opción como un número entero.
            opcion = key.nextInt();

            // El switch elige qué hacer. Cada break termina su caso.
            switch (opcion) {
                // La opción 0 hace que el ciclo termine.
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                // Pasa los arreglos a Registro para guardar nombres y precios.
                case 1:
                    Registro.registrarProductos(key, nombres, precios);

                    // Con el registro completo ya se pueden capturar ventas.
                    productosRegistrados = true;
                    // Al registrar otra vez, toca volver a capturar las ventas.
                    ventasCapturadas = false;
                    break;

                case 2:

                    // Solo pide las ventas si ya hay productos registrados.
                    if (productosRegistrados) {
                        Registro.capturarVentas(key, nombres, dias, ventas);
                        // Habilita los reportes cuando termina toda la captura.
                        ventasCapturadas = true;
                    } else {
                        System.out.println("Primero debes registrar los productos");
                    }
                    break;

                case 3:

                    // Muestra las unidades por producto y día.
                    Reportes.tablaVentas(nombres, ventas, dias, ventasCapturadas);
                    break;

                case 4:

                    // Muestra las unidades y el ingreso de cada producto.
                    Reportes.reporteVentas(nombres, precios, ventas, dias, ventasCapturadas);
                    break;

                case 5:

                    // Muestra el total de unidades por día.
                    Reportes.unidadesVendidasPorDia(nombres, ventas, dias, ventasCapturadas);
                    break;

                case 6:

                    // Busca el producto y el día con más unidades vendidas.
                    Reportes.productoYDiaMasVentas(nombres, ventas, dias, ventasCapturadas);
                    break;
                case 7:

                    // Muestra cuánto ingresó la tienda y cómo se clasifica.
                    Reportes.ingresoTotalClasificacion(precios, ventas, ventasCapturadas);
                    break;
                // Aquí llegan los números que no tienen opción en el menú.
                default:
                    System.out.println("Opcion invalida");
                    break;

            }

        } while (opcion != 0);
    }
}