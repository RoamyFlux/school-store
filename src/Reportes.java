// Consulta los arreglos y muestra resultados en la consola.
public class Reportes {
    // Muestra las unidades de cada producto por día.
    public static void tablaVentas(String[] nombres, int[][] ventas, String[] dias, boolean ventasCapturadas) {
        System.out.println("---Tabla de ventas---");

        // Todos los reportes necesitan una captura completa de ventas.
        if (!ventasCapturadas) {
            System.out.println("Primero debes capturar las ventas");
        }else {
            System.out.print("\t");
            // Primero imprime los días como encabezados de la tabla.
            for (int i=0; i<dias.length; i++) System.out.print(dias[i] + "\t");
            
            // Cada fila empieza con el nombre y sigue con las unidades de sus días.
            for (int i=0; i<nombres.length; i++) {
                System.out.print("\n");
                System.out.print(nombres[i] + "\t");
                for (int j=0; j<ventas[i].length; j++) System.out.print(ventas[i][j] + "\t\t");
            }
        }
        System.out.println("\n");
    }
    // Calcula las unidades y el ingreso de cada producto.
    public static void reporteVentas(String[] nombres, double[] precios, int[][] ventas, String[] dias, boolean ventasCapturadas) {
        if (!ventasCapturadas) {
            System.out.println("---Reporte de ventas---");
            System.out.println("Primero debes capturar las ventas");
        }else {
            for (int i=0; i<nombres.length; i++) {
                int totalUnidades = 0;

                // Suma las ventas de todos los días del producto actual.
                for (int j=0; j<dias.length; j++) {
                    totalUnidades += ventas[i][j];
                }

                // Multiplica las unidades vendidas por el precio del producto.
                double ingreso = (double) totalUnidades * precios[i];
                System.out.println(nombres[i] + "\t" + totalUnidades + "\t" + ingreso);
            }
        }
        System.out.println("\n");
    }
    // Suma las unidades de todos los productos para cada día.
    static void unidadesVendidasPorDia(String[] nombres, int[][] ventas, String[] dias, boolean ventasCapturadas) {
        System.out.println("---Unidades vendidas por dia---");
        
        if (!ventasCapturadas) {
            System.out.println("Primero debes capturar las ventas");
        }else {
            for (int i=0; i<dias.length; i++) {
                int totalUnidades = 0;

                for (int j=0; j<nombres.length; j++) {
                    // Aquí j es el producto e i es el día.
                    totalUnidades += ventas[j][i];
                }

                System.out.println(dias[i] + "\t\t" + totalUnidades);
            }
        }
        System.out.println("\n");
    }
    // Busca por separado el producto y el día con más unidades.
    public static void productoYDiaMasVentas(String[] nombres, int[][] ventas, String[] dias, boolean ventasCapturadas) {
        if (!ventasCapturadas) {
            System.out.println("Primero debes capturar las ventas");
        } else {
            // Suma cada fila para encontrar el producto más vendido.
            int mayorTotalProducto = 0;
            int indiceProductoMayor = 0;
            for (int iProductosF = 0; iProductosF < ventas.length; iProductosF++) {
                // Empieza la suma desde cero para cada producto.
                int totalProducto = 0;
                for (int jDiasC = 0; jDiasC < ventas[iProductosF].length; jDiasC++) {
                    totalProducto = totalProducto + ventas[iProductosF][jDiasC];
                }
                // Guarda el nuevo mayor total y su posición. Si hay empate, queda el primero.
                if (totalProducto > mayorTotalProducto) {
                    mayorTotalProducto = totalProducto;
                    indiceProductoMayor = iProductosF;
                }
            }
            System.out.println("Producto más vendido " + nombres[indiceProductoMayor] + " con " + mayorTotalProducto + " unidades.");
            // Suma cada columna para encontrar el día con más ventas.
            int mayorTotalDia = 0;
            int indiceDiaMayor = 0;
            for (int jDiasC = 0; jDiasC < dias.length; jDiasC++){
                // Empieza la suma desde cero para cada día.
                int totalDia = 0;
                for(int iProductosF = 0; iProductosF < ventas.length; iProductosF++){
                    totalDia = totalDia + ventas[iProductosF][jDiasC];
                }
                // Actualiza el día con más ventas solo si supera al anterior.
                if (totalDia > mayorTotalDia) {
                    mayorTotalDia = totalDia;
                    indiceDiaMayor = jDiasC;
                }
            }
            System.out.println("Día con más ventas " + dias[indiceDiaMayor] + " con " + mayorTotalDia + " unidades.");
        }
    }
    // Calcula el ingreso de la tienda y le asigna una categoría.
    public static void ingresoTotalClasificacion(double[] precios, int[][] ventas, boolean ventasCapturadas) {
        if (!ventasCapturadas) {
            System.out.println("Primero debes capturar las ventas");
        } else {
            // Suma el ingreso de todos los productos y días.
            double ingresoTotal = 0;
            for (int iProductosF = 0; iProductosF < ventas.length; iProductosF++) {
                for (int jDiasC = 0; jDiasC < ventas[iProductosF].length; jDiasC++) {
                    // Multiplica las unidades de la celda por el precio del producto.
                    ingresoTotal = ingresoTotal + ventas[iProductosF][jDiasC] * precios[iProductosF];
                }
            }
            // La clasificación depende del ingreso total.
            String clasificacion;
            // Excelente desde 1000, Buena desde 500 y Regular por debajo de 500.
            if (ingresoTotal >= 1000){
                clasificacion = "Excelente";
            } else if (ingresoTotal >= 500 && ingresoTotal < 1000) {
                clasificacion = "Buena";
            } else {
                clasificacion = "Regular";
            }
            System.out.println("Ingreso total: $" + ingresoTotal);
            System.out.println("Clasificación: " + clasificacion);
        }
    }
}
