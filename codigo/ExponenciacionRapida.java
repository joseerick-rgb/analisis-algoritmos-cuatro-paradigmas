/**
 * Exponenciación rápida (exponenciación binaria).
 *
 * Paradigma: divide y vencerás.
 *   e par   -> a^e = (a^(e/2))^2
 *   e impar -> a^e = a * a^(e-1)
 *
 * Recurrencia T(e) = T(e/2) + O(1)  =>  O(log e) multiplicaciones.
 */
public final class ExponenciacionRapida {

    private ExponenciacionRapida() { }

    /** a^e con e >= 0 (puede desbordar si el resultado no cabe en un long). */
    public static long potencia(long a, long e) {
        if (e < 0) throw new IllegalArgumentException("El exponente debe ser >= 0");
        long r = 1;
        while (e > 0) {
            if (e % 2 == 1) {
                r = r * a;      // bit en 1
            }
            a = a * a;          // elevar al cuadrado
            e = e / 2;          // mitad del exponente
        }
        return r;
    }

    /**
     * (a^e) mod m, la versión que se usa en criptografía (RSA, Diffie-Hellman).
     * Usa multiplicación modular segura, así que admite cualquier m > 0.
     */
    public static long potenciaModular(long a, long e, long m) {
        if (e < 0) throw new IllegalArgumentException("El exponente debe ser >= 0");
        if (m <= 0) throw new IllegalArgumentException("El módulo debe ser > 0");
        long r = 1 % m;
        a = Math.floorMod(a, m);
        while (e > 0) {
            if ((e & 1) == 1) {
                r = multiplicarMod(r, a, m);
            }
            a = multiplicarMod(a, a, m);
            e >>= 1;
        }
        return r;
    }

    /** (x * y) mod m sin desbordamiento. */
    static long multiplicarMod(long x, long y, long m) {
        if (m <= 3_037_000_499L) {          // x*y < 2^63: no hay desbordamiento
            return (x * y) % m;
        }
        return java.math.BigInteger.valueOf(x)
                .multiply(java.math.BigInteger.valueOf(y))
                .mod(java.math.BigInteger.valueOf(m))
                .longValue();
    }

    /** Método ingenuo O(e): multiplica a por sí mismo e veces. */
    public static long potenciaIngenua(long a, long e) {
        if (e < 0) throw new IllegalArgumentException("El exponente debe ser >= 0");
        long r = 1;
        for (long i = 0; i < e; i++) r *= a;
        return r;
    }

    /** Cuántas vueltas da el bucle de {@link #potencia(long, long)}: los bits de e. */
    public static int vueltas(long e) {
        int v = 0;
        while (e > 0) { v++; e /= 2; }
        return v;
    }

    public static void main(String[] args) {
        System.out.println("3^13 = " + potencia(3, 13) + "  (" + vueltas(13) + " vueltas del bucle)");
        System.out.println("7^1000 mod 13 = " + potenciaModular(7, 1000, 13));
    }
}
