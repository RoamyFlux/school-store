public class Reportes {
    public static void tablaVentas(String[] nombres, int[][] ventas, String[] dias, boolean ventasCapturadas) {
        System.out.println("\t\tTabla de ventas");

        if (!ventasCapturadas) {
            System.out.println("Primero debes capturar las ventas");
        }else {
            for (int i=0; i<dias.length; i++) System.out.println(dias[i] + "\t");
            
            for (int i=0; i<nombres.length; i++) {
                System.out.print("\n");
                System.out.print(nombres[i] + "\t");
                for (int j=0; j<ventas[i].length; j++) System.out.print(ventas[i][j] + "\t");
            }
        }
    }
    public static void reporteVentas(String[] nombres, double[] precios, int[][] ventas, String[] dias, boolean ventasCapturadas) {
        if (!ventasCapturadas) {
            System.out.println("Primero debes capturar las ventas");
        }else {
            System.out.println("\t\tReporte de ventas");

            for (int i=0; i<nombres.length; i++) {
                int totalUnidades = 0;

                for (int j=0; j<dias.length; j++) {
                    totalUnidades += ventas[i][j];
                }

                double ingreso = (double) totalUnidades * precios[i];
                System.out.println(nombres[i] + "\t" + totalUnidades + "\t" + ingreso);
            }
        }
    }
    public static void unidadesPorDia(String[] dias, int[][] ventas, boolean ventasCapturadas) {
        // Sumar verticalmente: cada columna representa un día.
        if (!ventasCapturadas) {
            System.out.println("Primero debes capturar las ventas");
        } else {
            for (int jDiasC = 0; jDiasC < dias.length; jDiasC++) {
                int totalDia = 0;  
                for(int iProductosF = 0; iProductosF < ventas.length; iProductosF++) {
                    totalDia = totalDia + ventas[iProductosF][jDiasC];
                }
                System.out.println(dias[jDiasC] + ": " + totalDia + " unidades.");
            }
        }
    }
}
