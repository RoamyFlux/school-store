public class Estadisticas {
    static void tablaVentas(String[] nombres, int[][] ventas, String[] dias, boolean ventasCapturadas) {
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
}