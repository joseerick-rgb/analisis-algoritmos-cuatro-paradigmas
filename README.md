# Cuatro algoritmos, cuatro paradigmas

![Pruebas](https://github.com/joseerick-rgb/analisis-algoritmos-cuatro-paradigmas/actions/workflows/pruebas.yml/badge.svg)
![Java 21](https://img.shields.io/badge/Java-21-orange)
![Licencia MIT](https://img.shields.io/badge/licencia-MIT-blue)

Trabajo del curso **Análisis de Algoritmos** (Universidad Nacional de Piura, 2026-II).
Se estudian cuatro algoritmos, cada uno de un paradigma de diseño distinto:

| # | Algoritmo | Paradigma | Complejidad | Idea clave |
|---|-----------|-----------|-------------|------------|
| 1 | Kadane | Programación dinámica | O(n) | `curr = max(a[i], curr + a[i])` |
| 2 | Exponenciación rápida | Divide y vencerás | O(log e) | Elevar al cuadrado y partir el exponente |
| 3 | Mochila fraccionaria | Voraz | O(n log n) | Ordenar por valor/peso |
| 4 | Búsqueda en anchura (BFS) | Exploración de grafos | O(V + E) | Cola FIFO, recorrido por niveles |

**Estudiante:** Infante Gonzales José Erick Alfonso
**Programa:** Ingeniería Informática
**Docente:** Walter Richard Paiva Ayala

## Enlaces

| Recurso | Enlace |
|---------|--------|
| Video de la exposición | https://www.youtube.com/watch?v=foRdMy918_o |
| Página interactiva | https://joseerick-rgb.github.io/analisis-algoritmos-cuatro-paradigmas/ |
| Diapositivas (Canva) | https://www.canva.com/d/Ywnyi5c3REsKPLY |
| Diapositivas (visor y PDF) | https://joseerick-rgb.github.io/analisis-algoritmos-cuatro-paradigmas/diapositivas.html |
| Guía de estudio (PDF) | https://joseerick-rgb.github.io/analisis-algoritmos-cuatro-paradigmas/Guia_de_estudio_Cuatro_Algoritmos.pdf |

## Contenido del repositorio

```
.
├── codigo/                     Código en Java
│   ├── Kadane.java
│   ├── ExponenciacionRapida.java
│   ├── MochilaFraccionaria.java
│   ├── BFS.java
│   ├── Pruebas.java            21 pruebas automáticas
│   └── Benchmark.java          Mediciones de rendimiento → resultados.csv
├── docs/                       Sitio publicado con GitHub Pages
│   ├── index.html              Página interactiva
│   ├── diapositivas.html       Visor de las 16 diapositivas
│   ├── Diapositivas_Cuatro_Algoritmos.pdf
│   ├── Guia_de_estudio_Cuatro_Algoritmos.pdf
│   └── Guion_de_exposicion.pdf
├── .github/workflows/pruebas.yml   Ejecuta las pruebas en cada cambio
├── LICENSE
└── README.md
```

## Página interactiva

La página (`docs/index.html`) no necesita instalar nada y tiene:

- **Fichas de teoría** de los cuatro algoritmos: problema, idea clave, complejidad y error común.
- **Simuladores paso a paso** con el pseudocódigo sincronizado: se resalta la línea que se ejecuta y se ven las variables. Se pueden cambiar los datos de entrada; en BFS también se puede generar un grafo aleatorio.
- **Laboratorios de complejidad** con gráficas: ejecutan los algoritmos en el navegador, cuentan sus operaciones y las comparan con la alternativa ingenua, en escala lineal o logarítmica.
- **Autoevaluación** de 10 preguntas con la explicación de cada respuesta.

## Cómo ejecutar el código

Requiere Java 17 o superior (el proyecto se prueba con Java 21).

```bash
cd codigo
javac -encoding UTF-8 -d out *.java

java -cp out Pruebas                 # 21 pruebas automáticas
java -cp out Kadane                  # ejemplo de cada algoritmo
java -cp out ExponenciacionRapida
java -cp out MochilaFraccionaria
java -cp out BFS
java -cp out Benchmark               # mediciones; guarda resultados.csv
```

En Windows, si las tildes se ven mal en la consola, ejecuta antes `chcp 65001`.

### Pruebas automáticas

`Pruebas.java` comprueba, entre otras cosas, que:

- Kadane da 6 en el ejemplo de la exposición, funciona con todos los números negativos y coincide con la fuerza bruta en 300 arreglos aleatorios.
- La exponenciación rápida coincide con el método ingenuo y con `BigInteger.modPow`, incluso con módulos de 61 bits.
- La mochila fraccionaria da 240 en el ejemplo, y la mochila 0/1 del mismo ejemplo da 220 (la estrategia voraz no sirve ahí).
- BFS visita A, B, C, D, E, F, G, calcula los niveles correctos y detecta grafos no conexos.

GitHub Actions las ejecuta en cada `push` (ver `.github/workflows/pruebas.yml`).

### Resultados de rendimiento

Mediana de varias ejecuciones con `Benchmark.java` (los tiempos cambian según la computadora):

| Algoritmo | Entrada | Eficiente | Ingenuo |
|-----------|---------|-----------|---------|
| Kadane vs fuerza bruta | n = 16 000 | 0,05 ms | 33,5 ms |
| Exponenciación rápida vs ingenua (mod p) | e = 1 000 000 | 0,0008 ms (20 vueltas) | 3,65 ms (10⁶ mult.) |
| Mochila fraccionaria | n = 160 000 | 45 ms | — |
| BFS (E = 4V) | V = 400 000 | 225 ms | — |

## Publicar la página con GitHub Pages

1. En el repositorio, entra a **Settings → Pages**.
2. En *Build and deployment*, elige **Deploy from a branch**, rama `main` y carpeta `/docs`.
3. Guarda. En uno o dos minutos la página estará en `https://joseerick-rgb.github.io/analisis-algoritmos-cuatro-paradigmas/`.

## Referencias

- Bentley, J. (1984). Programming pearls: Algorithm design techniques. *Communications of the ACM, 27*(9), 865–873.
- Cormen, T. H., Leiserson, C. E., Rivest, R. L., & Stein, C. (2022). *Introduction to algorithms* (4th ed.). MIT Press.
- Kleinberg, J., & Tardos, É. (2006). *Algorithm design*. Pearson/Addison-Wesley.
- Knuth, D. E. (1997). *The art of computer programming: Vol. 2. Seminumerical algorithms* (3rd ed.). Addison-Wesley.
- Moore, E. F. (1959). The shortest path through a maze. En *Proceedings of the International Symposium on the Theory of Switching* (pp. 285–292). Harvard University Press.

## Licencia

[MIT](LICENSE) © 2026 Infante Gonzales José Erick Alfonso
