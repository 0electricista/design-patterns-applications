# Práctica de patrones de diseño (DP1)

> **Rama de SOLUCIONES.** Todo el código está resuelto y los 67 tests pasan. Si aún no lo has intentado, vuelve a la rama `practica-patrones`.

Proyecto Java pequeño e independiente (sin Spring ni base de datos) para practicar **los 7 patrones de la live coding** de la app de ajedrez (`gii-is-DP1/design-patterns-applications`) y un **boletín de 5 ejercicios nivel examen**, todos con anotaciones **jpatterns** comprobadas por los tests, igual que en el Control Check.

Todo empieza en **rojo** (67 tests fallando). Tu trabajo es ponerlos en verde.

```
practica-patrones/
├── pom.xml                         Java 17, JUnit 5, jpatterns 0.0.1
├── mvnw / mvnw.cmd                 Maven incluido: no hace falta instalarlo
└── src
    ├── main/java/es/us/dp1
    │   ├── patrones/               PARTE 1: los patrones de la live coding
    │   │   ├── ajedrez/            modelo: Piece, ChessBoard, ChessMatch, User...
    │   │   ├── builder/  state/  command/  decorator/  composite/  flyweight/
    │   └── boletin/                PARTE 2: ejercicios tipo examen
    │       └── ej1/ ... ej5/
    └── test/java/es/us/dp1         los tests que tienes que poner en verde (¡no los toques!)
```

## 1. Descargarlo y ejecutarlo

Necesitas un **JDK 17 o superior** (`java -version`). Maven no hace falta: el proyecto trae `mvnw`.

```bash
git clone -b practica-patrones --single-branch \
    https://github.com/0electricista/design-patterns-applications2.git practica-patrones
cd practica-patrones

./mvnw test                                   # todos los tests   (en Windows: mvnw.cmd test)
./mvnw test -Dtest=StateTest                  # solo un patrón
./mvnw test -Dtest=StateTest#blackCannotMoveInWhitesTurn   # un único test
./mvnw test -Dtest='Ej*Test'                  # solo el boletín
```

También puedes abrir la carpeta en IntelliJ / VS Code / Eclipse como proyecto Maven y lanzar los tests con el botón ▶ de cada clase.

## 2. Parte 1: los patrones de la live coding

Hazlos **en este orden** (es el de la live coding y algunos usan lo anterior). Busca los `TODO` en cada paquete.

| # | Patrón | Qué haces | Dónde (`src/main/.../patrones`) | Test | Ramas de la live coding |
|---|--------|-----------|------------------------------|------|----------------------|
| 1 | **Builder** | Crear partidas STANDARD / SPEEDY con interfaz fluida y un director | `builder/` | `BuilderTest` | `builder` → `BuilderSolution` |
| 2 | **Prototype** | `clone()` profundo de `Piece`, `ChessBoard` y `ChessMatch` | `ajedrez/` | `PrototypeTest` | `prototype` → `prototypeManualSolution` |
| 3 | **State** | Turno de blancas / negras: quién puede mover | `state/` + `ChessMatch.movePiece/changeState` | `StateTest` | `state` → `stateSolution` |
| 4 | **Command** | Movimiento como objeto, con historial y deshacer | `command/` + `ChessMatch.executeCommand/undoLastCommand` | `CommandTest` | `command` → `commandSolution` |
| 5 | **Decorator** | Captura y promoción como "capas" sobre un movimiento | `decorator/` | `DecoratorTest` | `structural` → `structuralDecoratorSolution` |
| 6 | **Composite** | Enroque = 2 movimientos que se hacen y deshacen como uno | `composite/` | `CompositeTest` | → `structuralCompositeSolution` |
| 7 | **Flyweight** | Un único objeto compartido por cada (tipo, color) de pieza | `flyweight/` | `FlyweightTest` | → `structuralSolution` |

Dependencias: Decorator y Composite usan `MovePieceCommand` (haz antes Command). El resto es independiente.

Cada test tiene un método `annotations()` que comprueba las anotaciones jpatterns, como en el examen:

```java
assertAnnotated(WhiteMoveState.class, StatePattern.ConcreteState.class);
// Si falla:  La clase/interfaz WhiteMoveState debería estar anotada con @StatePattern.ConcreteState
```

## 3. Parte 2: boletín de ejercicios tipo examen

El enunciado completo, con ejemplos y soluciones comentadas, está en el [boletín](https://claude.ai/artifact/TevpSchzD8okKLwDVHyAEf). Resumen:

| Ej. | Dominio | Patrones | Paquete | Test |
|-----|---------|----------|---------|------|
| 1 | Reservas de hotel | Builder + Prototype | `boletin/ej1` | `Ej1Test` |
| 2 | Editor de texto con deshacer/rehacer | Command + Composite | `boletin/ej2` | `Ej2Test` |
| 3 | Tickets de soporte | State | `boletin/ej3` | `Ej3Test` |
| 4 | Cuotas de gimnasio | Decorator | `boletin/ej4` | `Ej4Test` |
| 5 | Butacas de cine | Flyweight + Composite | `boletin/ej5` | `Ej5Test` |

Aquí las clases vienen casi vacías (solo firmas): **tú decides los atributos, las clases intermedias y dónde va cada anotación**. Puedes añadir clases y métodos; no cambies las firmas que usan los tests.

## 4. Soluciones

Están en la rama **`practica-patrones-solucion`**, que es esta misma rama + un commit con todo resuelto. Para ver solo lo que cambia en un patrón:

```bash
git fetch origin practica-patrones-solucion
git diff HEAD origin/practica-patrones-solucion -- src/main/java/es/us/dp1/patrones/state
git diff HEAD origin/practica-patrones-solucion -- src/main/java/es/us/dp1/boletin/ej3
```

## 5. Chuleta de anotaciones jpatterns (`org.jpatterns.gof`)

| Patrón | Anotaciones |
|--------|-------------|
| Builder | `@BuilderPattern.Builder` · `.ConcreteBuilder(participants = {...})` · `.Director(participants = {...})` · `.Product` |
| Prototype | `@PrototypePattern.Prototype` · `.ConcretePrototype` |
| State | `@StatePattern.Context` · `.State` · `.ConcreteState` |
| Command | `@CommandPattern.Command` · `.ConcreteCommand` · `.Invoker` · `.Receiver` · `.Client` |
| Decorator | `@DecoratorPattern.Component` · `.ConcreteComponent` · `.Decorator` · `.ConcreteDecorator` |
| Composite | `@CompositePattern.Component` · `.Leaf` · `.Composite` |
| Flyweight | `@FlyweightPattern.Flyweight` · `.ConcreteFlyweight` · `.UnsharedConcreteFlyweight` · `.FlyweightFactory` |

Una clase puede llevar **varias** anotaciones si juega varios papeles (p. ej. `Command` es `@CommandPattern.Command` y `@CompositePattern.Component`).
