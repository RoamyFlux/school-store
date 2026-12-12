public class Reportes {
    public static void tablaVentas(String[] nombres, int[][] ventas, String[] dias, boolean ventasCapturadas) {
        System.out.println("---Tabla de ventas---");

        if (!ventasCapturadas) {
            System.out.println("Primero debes capturar las ventas");
        }else {
            System.out.print("\t");
            for (int i=0; i<dias.length; i++) System.out.print(dias[i] + "\t");
            
            for (int i=0; i<nombres.length; i++) {
                System.out.print("\n");
                System.out.print(nombres[i] + "\t");
                for (int j=0; j<ventas[i].length; j++) System.out.print(ventas[i][j] + "\t\t");
            }
        }
        System.out.println("\n");
    }
    public static void reporteVentas(String[] nombres, double[] precios, int[][] ventas, String[] dias, boolean ventasCapturadas) {
        if (!ventasCapturadas) {
            System.out.println("---Reporte de ventas---");
            System.out.println("Primero debes capturar las ventas");
        }else {
            for (int i=0; i<nombres.length; i++) {
                int totalUnidades = 0;

                for (int j=0; j<dias.length; j++) {
                    totalUnidades += ventas[i][j];
                }

                double ingreso = (double) totalUnidades * precios[i];
                System.out.println(nombres[i] + "\t" + totalUnidades + "\t" + ingreso);
            }
        }
        System.out.println("\n");
    }
    static void unidadesVendidasPorDia(String[] nombres, int[][] ventas, String[] dias, boolean ventasCapturadas) {
        System.out.println("---Unidades vendidas por dia---");
        
        if (!ventasCapturadas) {
            System.out.println("Primero debes capturar las ventas");
        }else {
            for (int i=0; i<dias.length; i++) {
                int totalUnidades = 0;

                for (int j=0; j<nombres.length; j++) {
                    totalUnidades += ventas[j][i];
                }

                System.out.println(dias[i] + "\t\t" + totalUnidades);
            }
        }
        System.out.println("\n");
    }
}
