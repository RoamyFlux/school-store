import java.util.Scanner;

// Pide los datos y los guarda en los arreglos que recibe de Main.
public class Registro {
    // Guarda el nombre y el precio de cada producto.
    public static void registrarProductos(Scanner key, String[] nombres, double[] precios) {
        key.nextLine(); // Consume el salto de línea que dejó la opción del menú.

        // i es la posición del producto que se está registrando.
        for (int i = 0; i < nombres.length; i++) {

        System.out.println("Ingresa nombre del producto #" + (i + 1) + ":");
        // nextLine lee el nombre completo, incluidos los espacios.
        nombres[i] = key.nextLine();

        // Vuelve a pedir el precio si es cero o negativo.
        do {
            System.out.println("Ingresa el precio de: " + nombres[i] + ":");
            // nextDouble permite leer precios con decimales.
            precios[i] = key.nextDouble();
    
            if (precios[i] <= 0) {
                    System.out.println("El precio debe ser mayor a 0.");
            }

            } while (precios[i] <= 0);

            // Pasa a la siguiente línea antes de pedir otro nombre.
            key.nextLine();
        }

        System.out.println("Productos registrados correctamente");

    }


    // Llena la matriz con las unidades que se vendieron.
    public static void capturarVentas(Scanner key, String[] nombres, String[] dias, int[][] ventas) {
        // Recorre los cinco días de cada producto.
        for (int i = 0; i < nombres.length; i++) {
            // i indica el producto y j indica el día.
            for (int j = 0; j < dias.length; j++) {
                // El cero es válido y significa que no hubo ventas.
                do {
                    System.out.println("Ingrese las ventas de " + nombres[i] + ", dia " + dias[j]);
                    // Guarda las unidades en la celda de ese producto y día.
                    ventas[i][j] = key.nextInt();

                    // Si las unidades son negativas, vuelve a pedir la misma celda.
                    if (ventas[i][j] < 0) {
                        System.out.println("Las unidades no pueden ser negativas");
                        }

                } while (ventas[i][j] < 0);
            }
        }

    }
}

