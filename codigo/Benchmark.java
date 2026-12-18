import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Mediciones de rendimiento.
 * Compara cada algoritmo con su alternativa lenta y guarda los resultados en resultados.csv.
 *
 * Uso: java Benchmark
 */
public final class Benchmark {

    private static final Random RND = new Random(42);
    private static volatile long sumidero;   // evita que el JIT elimine el trabajo

    /** Mediana de varias ejecuciones, en milisegundos. */
    private static double medir(Runnable tarea, int repeticiones) {
        tarea.run(); tarea.run();            // calentamiento
        double[] t = new double[repeticiones];
        for (int i = 0; i < repeticiones; i++) {
            long ini = System.nanoTime();
            tarea.run();
            t[i] = (System.nanoTime() - ini) / 1e6;
        }
        java.util.Arrays.sort(t);
        return t[repeticiones / 2];
    }

    public static void main(String[] args) throws IOException {
        List<String> filas = new ArrayList<>();
        filas.add("algoritmo,n,tiempo_ms,referencia,tiempo_referencia_ms");

        System.out.println("== Kadane O(n) vs fuerza bruta O(n^2)");
        for (int n : new int[] {1_000, 2_000, 4_000, 8_000, 16_000}) {
            int[] a = RND.ints(n, -100, 101).toArray();
            double tk = medir(() -> sumidero += Kadane.sumaMaxima(a), 7);
            double tb = medir(() -> sumidero += Kadane.fuerzaBruta(a), 3);
            System.out.printf("n=%6d  Kadane %8.3f ms   fuerza bruta %9.3f ms%n", n, tk, tb);
            filas.add(String.format("kadane,%d,%.4f,fuerza_bruta,%.4f", n, tk, tb));
        }

        System.out.println("== Exponenciación: vueltas del bucle O(log e) vs multiplicaciones ingenuas O(e)");
        for (long e : new long[] {10, 100, 1_000, 10_000, 100_000, 1_000_000}) {
            final long ee = e;
            double tr = medir(() -> sumidero += ExponenciacionRapida.potenciaModular(7, ee, 1_000_000_007L), 7);
            double ti = medir(() -> {
                long r = 1;
                for (long i = 0; i < ee; i++) r = (r * 7) % 1_000_000_007L;
                sumidero += r;
            }, 5);
            System.out.printf("e=%8d  rápida %8.4f ms (%2d vueltas)   ingenua %9.4f ms (%d mult.)%n",
                    e, tr, ExponenciacionRapida.vueltas(e), ti, e);
            filas.add(String.format("exponenciacion,%d,%.4f,ingenua,%.4f", e, tr, ti));
        }

        System.out.println("== Mochila fraccionaria O(n log n)");
        for (int n : new int[] {10_000, 20_000, 40_000, 80_000, 160_000}) {
            List<MochilaFraccionaria.Objeto> objs = new ArrayList<>();
            double pesoTotal = 0;
            for (int i = 0; i < n; i++) {
                double p = 1 + RND.nextInt(100);
                pesoTotal += p;
                objs.add(new MochilaFraccionaria.Objeto("o" + i, p, RND.nextInt(1000)));
            }
            final double cap = pesoTotal / 3;
            double tm = medir(() -> sumidero += (long) MochilaFraccionaria.resolver(objs, cap).valorTotal(), 5);
            System.out.printf("n=%7d  %8.3f ms%n", n, tm);
            filas.add(String.format("mochila,%d,%.4f,,", n, tm));
        }

        System.out.println("== BFS O(V + E) (grafo aleatorio con E = 4V)");
        for (int v : new int[] {50_000, 100_000, 200_000, 400_000}) {
            int[][] aristas = new int[4 * v][];
            for (int i = 0; i < aristas.length; i++) aristas[i] = new int[] {RND.nextInt(v), RND.nextInt(v)};
            List<List<Integer>> g = BFS.grafo(v, aristas);
            double tb = medir(() -> sumidero += BFS.recorrido(g, 0).size(), 5);
            System.out.printf("V=%7d E=%8d  %8.3f ms%n", v, aristas.length, tb);
            filas.add(String.format("bfs,%d,%.4f,,", v, tb));
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter("resultados.csv"))) {
            filas.forEach(pw::println);
        }
        System.out.println("Resultados guardados en resultados.csv");
    }
}
