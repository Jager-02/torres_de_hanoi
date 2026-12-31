# Torres de Hanoi

> *"Mi primer proyecto real en Ingeniería en Sistemas — hecho a base de horas de estudio, videos, pruebas y error, mucho antes de que existiera la IA."*

Este repositorio guarda con cariño una versión especial de **Torres de Hanoi** escrita en **Java (Swing)** como parte de **IPC1 (Práctica 2)**. Más allá de la simplicidad o de los detalles propios de estar empezando, este proyecto representa el momento en que la programación dejó de ser solo teoría en un cuaderno y se convirtió en algo que podía ver, tocar y jugar en pantalla.

## ¿Por qué este proyecto tiene un valor sentimental?

Fue **la primera aplicación completa que construí** al iniciar mi carrera en Ingeniería en Sistemas, en una época en la que no existían asistentes de IA para pedir un fragmento de código o explicar un error al instante.

Todo lo que hay aquí salió de:
- **Horas de videos y documentación**, entendiendo desde cero cómo funcionaba `JFrame`, `JPanel`, `JButton`, `ActionListener` y los hilos (`Thread`) en Java.
- **Ordenar cada botón e imagen a mano**, calculando coordenadas `(x, y)` píxel por píxel con `setBounds(...)`.
- **Romperse la cabeza buscando la lógica** de cómo representar cada torre, validar que un disco grande no quedara encima de uno pequeño, calcular posiciones de los cilindros al moverse y hacer que todo coincidiera visualmente.
- **Prueba, error y paciencia** hasta ver por primera vez la ventana abrirse, los discos moverse y la recursividad del modo automático resolver el problema.

Se conserva intencionalmente tal como fue escrito en aquel momento: como una cápsula del tiempo de mis inicios como desarrollador.

## ¿Qué incluye la aplicación?

Una interfaz gráfica de escritorio hecha en **Java Swing** sin dependencias externas:

- **Menú principal:** acceso a *Nuevo Juego*, *Juego Automático*, *Top 5*, *Configuración* y *Salir*.
- **Modo de juego interactivo:**
  - 3 torres con discos numerados y de colores que se mueven entre postes con flechas izquierda/derecha.
  - Validación de las reglas clásicas de Torres de Hanoi.
  - Contador de movimientos y temporizador regresivo en segundo plano (`Temporizador`).
  - Potenciador (`+10s`) y debilitador (`-10s`) animados mediante un hilo independiente (`Penalizadores`).
- **Juego automático:** implementación recursiva del algoritmo clásico de Torres de Hanoi con bitácora paso a paso y conteo de movimientos (`JuegoAutomatico`).
- **Configuración:** permite elegir entre **3 y 7 discos** y ajustar el **tiempo de partida** en segundos (por defecto: `3` discos y `120` segundos).
- **Top 5 en memoria:** al completar el reto se solicita el nombre del jugador (`GuardarJugador`) y se ordenan las mejores puntuaciones por menor cantidad de movimientos (`Top5`).
- **Documentación original:** incluye `Manual de usuario.pdf`, `Manual Técnico.pdf` y `NOTA!.txt`.

## Requisitos

- **Java JDK 8** (el proyecto se creó y probó originalmente con **Amazon Corretto 8**).

## Cómo ejecutarlo

> **Importante (ver `NOTA!.txt`):** las imágenes de botones y etiquetas se cargan con rutas relativas (`src/Imagenes/...`). Ejecuta siempre el proyecto **desde la raíz de esta carpeta**; de lo contrario, la ventana aparecerá en blanco.

### Opción 1: usando el `.jar` del Release

Descarga `TorresDeHanoi_0.1.jar` desde la sección de [Releases](https://github.com/Jager-02/torres_de_hanoi/releases), colócalo en la raíz del repositorio (junto a la carpeta `src/`) y ejecuta:

```powershell
java -jar TorresDeHanoi_0.1.jar
```

### Opción 2: compilando desde el código fuente

```powershell
javac -encoding UTF-8 -d out\production\TorresDeHanoi_0.1 src\Main.java src\Juego\*.java src\PantallaPrincipal\*.java
java -cp out\production\TorresDeHanoi_0.1 Main
```

En Linux/macOS:

```bash
javac -encoding UTF-8 -d out/production/TorresDeHanoi_0.1 src/Main.java src/Juego/*.java src/PantallaPrincipal/*.java
java -cp out/production/TorresDeHanoi_0.1 Main
```

## Estructura del proyecto

```text
torres_de_hanoi/
├── src/
│   ├── Main.java                       # Punto de entrada
│   ├── PantallaPrincipal/
│   │   └── PantallaPrincipal.java      # Menú principal
│   ├── Juego/
│   │   ├── Juego.java                  # Tablero y lógica del juego manual
│   │   ├── JuegoAutomatico.java        # Solución recursiva y bitácora
│   │   ├── Configuracion.java          # Cantidad de discos y tiempo límite
│   │   ├── Temporizador.java           # Hilo del reloj regresivo
│   │   ├── Penalizadores.java          # Hilo de potenciador / debilitador
│   │   ├── GuardarJugador.java         # Registro del jugador al ganar
│   │   └── Top5.java                   # Tabla de los 5 mejores puntajes
│   ├── Imagenes/                       # Recursos gráficos PNG
│   └── META-INF/
│       └── MANIFEST.MF
├── Manual de usuario.pdf
├── Manual Técnico.pdf
├── NOTA!.txt
├── TorresDeHanoi_0.1.iml
└── .gitignore
```

## Nota final

Si alguna vez revisas el código y ves detalles mejorables, recuerda: ese es precisamente su encanto. Todo ingeniero tiene un primer proyecto que encendió la chispa; este fue el mío.
