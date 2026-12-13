import java.util.Scanner;

public class Registro {
    public static void registrarProductos(Scanner key, String[] nombres, double[] precios) {
        key.nextLine(); // Consume el salto de línea que dejó la opción del menú.

        for (int i = 0; i < nombres.length; i++) {

        System.out.println("Ingresa nombre del producto #" + (i + 1) + ":");
        nombres[i] = key.nextLine();

        // Vuelve a pedir el precio si es cero o negativo.
        do {
            System.out.println("Ingresa el precio de: " + nombres[i] + ":");
            precios[i] = key.nextDouble();
    
            if (precios[i] <= 0) {
                    System.out.println("El precio debe ser mayor a 0.");
            }

            } while (precios[i] <= 0);

            key.nextLine();
        }

        System.out.println("Productos registrados correctamente");

    }


    public static void capturarVentas(Scanner key, String[] nombres, String[] dias, int[][] ventas) {
        // Recorre los cinco días de cada producto.
        for (int i = 0; i < nombres.length; i++) {
            for (int j = 0; j < dias.length; j++) {
                // El cero es válido y significa que no hubo ventas.
                do {
                    System.out.println("Ingrese las ventas de " + nombres[i] + ", dia " + dias[j]);
                    ventas[i][j] = key.nextInt();

                    if (ventas[i][j] < 0) {
                        System.out.println("Las unidades no pueden ser negativas");
                        }

                } while (ventas[i][j] < 0);
            }
        }

    }
}

