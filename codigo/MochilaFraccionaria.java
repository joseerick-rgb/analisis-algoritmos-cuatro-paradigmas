import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Mochila fraccionaria.
 *
 * Paradigma: algoritmo voraz.
 *   1. Ordenar los objetos por densidad = valor / peso, de mayor a menor.
 *   2. Tomarlos enteros mientras quepan; del primero que no cabe, tomar la fracción que entra.
 *
 * Complejidad: O(n log n) por el ordenamiento; el recorrido es O(n).
 */
public final class MochilaFraccionaria {

    private MochilaFraccionaria() { }

    /** Un objeto con nombre, peso (> 0) y valor (>= 0). */
    public record Objeto(String nombre, double peso, double valor) {
        public Objeto {
            if (peso <= 0) throw new IllegalArgumentException("El peso debe ser > 0");
            if (valor < 0) throw new IllegalArgumentException("El valor debe ser >= 0");
        }
        public double densidad() { return valor / peso; }
    }

    /** Lo que se lleva de un objeto: qué fracción (0..1) y cuánto aporta. */
    public record Eleccion(Objeto objeto, double fraccion, double aporte) { }

    /** Resultado: valor total y lista de elecciones en el orden en que se tomaron. */
    public record Resultado(double valorTotal, List<Eleccion> elecciones) { }

    public static Resultado resolver(List<Objeto> objetos, double capacidad) {
        if (capacidad < 0) throw new IllegalArgumentException("La capacidad debe ser >= 0");
        List<Objeto> orden = new ArrayList<>(objetos);
        orden.sort(Comparator.comparingDouble(Objeto::densidad).reversed());

        double restante = capacidad;
        double total = 0;
        List<Eleccion> elecciones = new ArrayList<>();
        for (Objeto o : orden) {
            if (restante <= 0) break;
            double toma = Math.min(o.peso(), restante);
            double aporte = toma * o.densidad();
            total += aporte;
            restante -= toma;
            elecciones.add(new Eleccion(o, toma / o.peso(), aporte));
        }
        return new Resultado(total, elecciones);
    }

    /**
     * Mochila 0/1 por programación dinámica (pesos enteros), para mostrar
     * que la estrategia voraz no sirve cuando no se pueden partir los objetos.
     */
    public static int mochila01(int[] pesos, int[] valores, int capacidad) {
        int[] dp = new int[capacidad + 1];
        for (int i = 0; i < pesos.length; i++) {
            for (int w = capacidad; w >= pesos[i]; w--) {
                dp[w] = Math.max(dp[w], dp[w - pesos[i]] + valores[i]);
            }
        }
        return dp[capacidad];
    }

    public static void main(String[] args) {
        List<Objeto> objetos = List.of(
                new Objeto("A", 10, 60),
                new Objeto("B", 20, 100),
                new Objeto("C", 30, 120));
        Resultado r = resolver(objetos, 50);
        for (Eleccion e : r.elecciones()) {
            System.out.printf("%s: se lleva %.0f%% -> aporta %.1f%n",
                    e.objeto().nombre(), e.fraccion() * 100, e.aporte());
        }
        System.out.println("Valor total = " + r.valorTotal());
        System.out.println("Mochila 0/1 (sin partir) = " + mochila01(new int[] {10, 20, 30}, new int[] {60, 100, 120}, 50));
    }
}
