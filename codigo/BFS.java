import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

/**
 * Búsqueda en anchura (BFS).
 *
 * Paradigma: exploración de grafos.
 * Recorre el grafo por niveles usando una cola FIFO. En un grafo sin pesos,
 * el nivel de cada vértice es su distancia mínima (en aristas) desde el origen.
 *
 * Complejidad: O(V + E) con lista de adyacencia.
 */
public final class BFS {

    private BFS() { }

    /** Crea un grafo no dirigido con n vértices a partir de una lista de aristas {u, v}. */
    public static List<List<Integer>> grafo(int n, int[][] aristas) {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        for (int[] e : aristas) {
            g.get(e[0]).add(e[1]);
            g.get(e[1]).add(e[0]);
        }
        return g;
    }

    /** Orden en que BFS visita los vértices desde s. */
    public static List<Integer> recorrido(List<List<Integer>> g, int s) {
        boolean[] vis = new boolean[g.size()];
        Queue<Integer> cola = new ArrayDeque<>();
        List<Integer> orden = new ArrayList<>();
        vis[s] = true;
        cola.add(s);
        while (!cola.isEmpty()) {
            int u = cola.poll();
            orden.add(u);
            for (int v : g.get(u)) {
                if (!vis[v]) {
                    vis[v] = true;
                    cola.add(v);
                }
            }
        }
        return orden;
    }

    /** Distancia mínima (en aristas) desde s a cada vértice; -1 si no se puede llegar. */
    public static int[] distancias(List<List<Integer>> g, int s) {
        int[] dist = new int[g.size()];
        Arrays.fill(dist, -1);
        Queue<Integer> cola = new ArrayDeque<>();
        dist[s] = 0;
        cola.add(s);
        while (!cola.isEmpty()) {
            int u = cola.poll();
            for (int v : g.get(u)) {
                if (dist[v] == -1) {
                    dist[v] = dist[u] + 1;
                    cola.add(v);
                }
            }
        }
        return dist;
    }

    /** true si desde el vértice 0 se llega a todos los demás. */
    public static boolean esConexo(List<List<Integer>> g) {
        if (g.isEmpty()) return true;
        return recorrido(g, 0).size() == g.size();
    }

    public static void main(String[] args) {
        // Grafo de la exposición: A=0, B=1, C=2, D=3, E=4, F=5, G=6
        int[][] aristas = { {0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 5}, {4, 5}, {5, 6} };
        List<List<Integer>> g = grafo(7, aristas);
        StringBuilder sb = new StringBuilder();
        for (int v : recorrido(g, 0)) sb.append((char) ('A' + v)).append(' ');
        System.out.println("Orden de visita: " + sb.toString().trim());
        System.out.println("Distancias desde A: " + Arrays.toString(distancias(g, 0)));
    }
}
