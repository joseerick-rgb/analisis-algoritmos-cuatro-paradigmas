/**
 * Algoritmo de Kadane: subarreglo contiguo de suma máxima.
 *
 * Paradigma: programación dinámica.
 *   curr(i) = max(a[i], curr(i-1) + a[i])   -> mejor suma que termina en i
 *   best    = max(best, curr(i))            -> mejor suma vista hasta ahora
 *
 * Complejidad: O(n) en tiempo y O(1) en espacio extra.
 */
public final class Kadane {

    private Kadane() { }

    /** Devuelve la suma máxima de un subarreglo contiguo (no vacío). */
    public static long sumaMaxima(int[] a) {
        validar(a);
        long curr = a[0];
        long best = a[0];
        for (int i = 1; i < a.length; i++) {
            curr = Math.max(a[i], curr + a[i]);
            best = Math.max(best, curr);
        }
        return best;
    }

    /**
     * Igual que {@link #sumaMaxima(int[])}, pero también devuelve dónde empieza
     * y dónde termina el subarreglo: {suma, inicio, fin} (índices inclusivos).
     */
    public static long[] subarregloMaximo(int[] a) {
        validar(a);
        long curr = a[0], best = a[0];
        int inicioActual = 0, inicio = 0, fin = 0;
        for (int i = 1; i < a.length; i++) {
            if (a[i] > curr + a[i]) {      // conviene reiniciar la racha aquí
                curr = a[i];
                inicioActual = i;
            } else {
                curr = curr + a[i];
            }
            if (curr > best) {
                best = curr;
                inicio = inicioActual;
                fin = i;
            }
        }
        return new long[] { best, inicio, fin };
    }

    /** Versión de fuerza bruta O(n^2), solo para comparar en pruebas y mediciones. */
    public static long fuerzaBruta(int[] a) {
        validar(a);
        long best = Long.MIN_VALUE;
        for (int i = 0; i < a.length; i++) {
            long suma = 0;
            for (int j = i; j < a.length; j++) {
                suma += a[j];
                best = Math.max(best, suma);
            }
        }
        return best;
    }

    private static void validar(int[] a) {
        if (a == null || a.length == 0) {
            throw new IllegalArgumentException("El arreglo no puede estar vacío");
        }
    }

    public static void main(String[] args) {
        int[] a = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        long[] r = subarregloMaximo(a);
        System.out.println("Arreglo: " + java.util.Arrays.toString(a));
        System.out.println("Suma máxima = " + r[0] + " (posiciones " + r[1] + " a " + r[2] + ")");
    }
}
