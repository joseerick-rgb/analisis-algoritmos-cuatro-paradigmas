import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * Pruebas automáticas de los cuatro algoritmos.
 * No necesita librerías: se compila y se ejecuta con javac/java.
 * Termina con código 1 si alguna prueba falla (así GitHub Actions marca el error).
 */
public final class Pruebas {

    private static int ok = 0;
    private static int fallos = 0;

    private static void comprobar(String nombre, boolean condicion) {
        if (condicion) {
            ok++;
            System.out.println("  [OK]    " + nombre);
        } else {
            fallos++;
            System.out.println("  [FALLA] " + nombre);
        }
    }

    private static boolean lanza(Runnable r) {
        try { r.run(); return false; } catch (IllegalArgumentException e) { return true; }
    }

    public static void main(String[] args) {
        Random rnd = new Random(2026);

        System.out.println("Kadane");
        comprobar("ejemplo de la exposición da 6",
                Kadane.sumaMaxima(new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4}) == 6);
        comprobar("posiciones del subarreglo máximo son 3 a 6",
                Arrays.equals(Kadane.subarregloMaximo(new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4}), new long[] {6, 3, 6}));
        comprobar("todos negativos devuelve el mayor",
                Kadane.sumaMaxima(new int[] {-8, -3, -6, -2, -5}) == -2);
        comprobar("un solo elemento", Kadane.sumaMaxima(new int[] {7}) == 7);
        boolean igual = true;
        for (int k = 0; k < 300; k++) {
            int[] a = rnd.ints(1 + rnd.nextInt(40), -50, 51).toArray();
            if (Kadane.sumaMaxima(a) != Kadane.fuerzaBruta(a)) { igual = false; break; }
        }
        comprobar("coincide con fuerza bruta en 300 arreglos aleatorios", igual);
        comprobar("arreglo vacío lanza excepción", lanza(() -> Kadane.sumaMaxima(new int[0])));

        System.out.println("Exponenciación rápida");
        comprobar("3^13 = 1 594 323", ExponenciacionRapida.potencia(3, 13) == 1_594_323L);
        comprobar("a^0 = 1", ExponenciacionRapida.potencia(12345, 0) == 1);
        boolean igualPot = true;
        for (int b = -5; b <= 5; b++) {
            for (int e = 0; e <= 20; e++) {
                if (ExponenciacionRapida.potencia(b, e) != ExponenciacionRapida.potenciaIngenua(b, e)) igualPot = false;
            }
        }
        comprobar("coincide con el método ingenuo (bases -5..5, exponentes 0..20)", igualPot);
        comprobar("7^1000 mod 13 coincide con BigInteger",
                ExponenciacionRapida.potenciaModular(7, 1000, 13)
                        == java.math.BigInteger.valueOf(7).modPow(java.math.BigInteger.valueOf(1000), java.math.BigInteger.valueOf(13)).longValue());
        comprobar("módulo grande sin desbordar (Mersenne 2^61-1)",
                ExponenciacionRapida.potenciaModular(123_456_789L, 987_654_321L, 2305843009213693951L)
                        == java.math.BigInteger.valueOf(123_456_789L).modPow(java.math.BigInteger.valueOf(987_654_321L),
                                java.math.BigInteger.valueOf(2305843009213693951L)).longValue());
        comprobar("13 necesita 4 vueltas y 1000 necesita 10",
                ExponenciacionRapida.vueltas(13) == 4 && ExponenciacionRapida.vueltas(1000) == 10);

        System.out.println("Mochila fraccionaria");
        List<MochilaFraccionaria.Objeto> objs = List.of(
                new MochilaFraccionaria.Objeto("A", 10, 60),
                new MochilaFraccionaria.Objeto("B", 20, 100),
                new MochilaFraccionaria.Objeto("C", 30, 120));
        MochilaFraccionaria.Resultado r = MochilaFraccionaria.resolver(objs, 50);
        comprobar("ejemplo de la exposición da 240", Math.abs(r.valorTotal() - 240) < 1e-9);
        comprobar("de C se lleva 2/3", Math.abs(r.elecciones().get(2).fraccion() - 2.0 / 3) < 1e-9);
        comprobar("capacidad 0 da valor 0", MochilaFraccionaria.resolver(objs, 0).valorTotal() == 0);
        comprobar("capacidad sobrante: se lleva todo (280)",
                Math.abs(MochilaFraccionaria.resolver(objs, 1000).valorTotal() - 280) < 1e-9);
        comprobar("la mochila 0/1 del mismo ejemplo da 220 (voraz no sirve ahí)",
                MochilaFraccionaria.mochila01(new int[] {10, 20, 30}, new int[] {60, 100, 120}, 50) == 220);

        System.out.println("BFS");
        int[][] aristas = { {0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 5}, {4, 5}, {5, 6} };
        List<List<Integer>> g = BFS.grafo(7, aristas);
        comprobar("orden de visita A B C D E F G", BFS.recorrido(g, 0).equals(List.of(0, 1, 2, 3, 4, 5, 6)));
        comprobar("distancias por niveles 0,1,1,2,2,2,3",
                Arrays.equals(BFS.distancias(g, 0), new int[] {0, 1, 1, 2, 2, 2, 3}));
        List<List<Integer>> dos = BFS.grafo(4, new int[][] { {0, 1}, {2, 3} });
        comprobar("grafo con dos partes no es conexo", !BFS.esConexo(dos) && BFS.esConexo(g));
        comprobar("vértice inalcanzable tiene distancia -1", BFS.distancias(dos, 0)[3] == -1);

        System.out.println();
        System.out.println(ok + " pruebas correctas, " + fallos + " fallidas");
        if (fallos > 0) System.exit(1);
    }
}
