# 🧩 Simulacro Control Check 2 · #2 — Academia de ajedrez

> Simulacro de práctica con el formato del Control Check 2 de DP1 (curso 2026/27):
> **5 ejercicios independientes de 2 puntos cada uno**. Rama del enunciado: `simulacro-2`.
> La solución está en la rama `simulacro-2-solucion` (¡no la mires hasta terminar!).

## 🧾 Enunciado

La aplicación de ajedrez incorpora una **academia**. Cada entrenador (`Coach`) tiene un nombre y una
tarifa por hora (`hourlyRate`). Los entrenadores imparten cursos (`Course`) con un título, un nivel
(`CourseLevel`: `BEGINNER`, `INTERMEDIATE`, `ADVANCED`), un precio, una fecha de inicio y un conjunto de
alumnos (`User`).

```text
┌─────────────────────┐ 1        0..* ┌───────────────────────┐ 0..*      0..* ┌──────────┐
│        Coach        │◄──────────────│        Course         │───────────────►│   User   │
├─────────────────────┤     coach     ├───────────────────────┤    students    ├──────────┤
│ name: String        │               │ title: String         │                │ username │
│ hourlyRate: Double  │               │ level: CourseLevel    │                └──────────┘
└─────────────────────┘               │ price: Double         │
                                      │ startDate: LocalDate  │
                                      └───────────────────────┘
```

Las entidades ya están mapeadas y `data.sql` contiene los datos (sección *Simulacro CC2 #2*). El código
está en el paquete `es.us.dp1.teachers.chess.academy`.

### Datos de prueba (resumen)

| Coach | Tarifa |
|---|---|
| 1 Judit Ruiz | 40 €/h |
| 2 Pablo Marin | 25 €/h |
| 3 Elena Sanz | 60 €/h |
| 4 Tomas Vidal | 30 €/h (sin cursos) |

| id | Curso | Nivel | Precio | Inicio | Coach | Nº alumnos |
|---|---|---|---|---|---|---|
| 1 | Aperturas para principiantes | BEGINNER | 60 | 2026-10-01 | 2 | 3 |
| 2 | Finales basicos | BEGINNER | 45 | 2026-11-05 | 1 | 2 |
| 3 | Tactica de combinacion | INTERMEDIATE | 90 | 2026-10-15 | 1 | 4 |
| 4 | Estrategia posicional | INTERMEDIATE | 120 | 2027-01-10 | 3 | 2 |
| 5 | Preparacion de torneos | ADVANCED | 200 | 2027-02-01 | 3 | 3 |
| 6 | Mates elementales | BEGINNER | 30 | 2027-01-20 | 2 | 5 |
| 7 | Defensa siciliana | INTERMEDIATE | 75 | 2027-03-01 | 2 | 0 |

## 🧪 Instrucciones

| Ejercicio | Qué se pide | Pruebas que lo corrigen |
|---|---|---|
| 1 | Consulta JPQL | `src/test/java/.../Test1.java` |
| 2 | Patrones de diseño + jpatterns | `src/test/java/.../Test2.java` |
| 3 | Pruebas unitarias | `src/test/java/.../Test3.java` (ejecuta **tus** pruebas) |
| 4 | Endpoint REST | `src/test/java/.../Test4.java` |
| 5 | Componente React | `frontend/src/academy/CoachCourses.test.jsx` |

```bash
./mvnw test -Dtest='Test*'                       # backend (ejercicios 1-4)
cd frontend && npm install && npm test           # frontend (ejercicio 5)
```

Tu nota en cada ejercicio es proporcional al porcentaje de pruebas que pasan. No cambies firmas de
métodos ni modifiques las pruebas. Un proyecto que no compila o no arranca obtiene un 0.

---

## 🧩 Ejercicio 1 – Consulta JPQL (2 puntos)

Modifica la consulta del método `findCoursesByLevelAndMaxCoachRate` de `CourseRepository`:

```java
List<Course> findCoursesByLevelAndMaxCoachRate(CourseLevel level, Double maxRate, Integer minStudents);
```

Debe devolver los cursos del **nivel indicado**, impartidos por entrenadores cuya **tarifa por hora es
menor o igual que `maxRate`** y que tengan **al menos `minStudents` alumnos**, ordenados por **número de
alumnos descendente**.

```text
level = INTERMEDIATE, maxRate = 100, minStudents = 1
  curso 3 (coach 1, 40 €/h ✅, 4 alumnos ✅)
  curso 4 (coach 3, 60 €/h ✅, 2 alumnos ✅)
  curso 7 (coach 2, 25 €/h ✅, 0 alumnos ❌)
Resultado: [3, 4]
```

> 💡 En JPQL puedes usar `SIZE(coleccion)` para contar los elementos de una colección.

Además, crea en `AcademyService` el método `getCoursesByLevelAndMaxCoachRate(CourseLevel level, Double maxRate, Integer minStudents)`
que delegue en el repositorio.

## 🧩 Ejercicio 2 – Patrones de diseño (2 puntos)

Completa las clases de los paquetes `...academy.plans` y `...academy.board`. Para cada requisito,
**elige el patrón visto en clase más adecuado**, impleméntalo y **anota cada clase/interfaz con su rol**
usando las anotaciones de [jpatterns](https://github.com/jexp/jpatterns/tree/master/src/test/java/org/jpatterns/gof).

**Requisito A – Planes de entrenamiento.** Un `TrainingPlan` tiene muchas partes opcionales (táctica,
finales, aperturas, torneo final) y una duración. Queremos **construirlo paso a paso** con la interfaz
`TrainingPlanBuilder` y poder obtener **representaciones distintas con el mismo proceso de construcción**:

- `OnlineTrainingPlanBuilder`: cada sesión cuesta **10 €**.
- `InPersonTrainingPlanBuilder`: cada sesión cuesta **25 €**.
- `reset(name)` empieza un plan **nuevo** (no debe arrastrar partes del anterior).

`TrainingPlan.getTotalPrice()` = semanas × sesiones por semana × precio por sesión (+ **50 €** si incluye
torneo final). Los planes predefinidos los construye `TrainingPlanDirector`:

| Plan | Nombre | Semanas × sesiones | Partes | Online | Presencial |
|---|---|---|---|---|---|
| `makeIntensivePlan` | `"Intensivo"` | 4 × 5 | táctica, finales, aperturas, torneo final | 250 € | 550 € |
| `makeWeekendPlan` | `"Fin de semana"` | 8 × 2 | solo táctica | 160 € | 400 € |

**Requisito B – Pizarra de análisis con deshacer.** Durante una clase el entrenador realiza acciones
sobre una `AnalysisBoard` (ya implementada): añadir una anotación (`AddAnnotationAction`) o resaltar una
casilla (`HighlightSquareAction`). Las acciones se ejecutan a través de `LessonRecorder`, que guarda el
historial y permite **deshacer la última acción** (`undoLast()`), en orden inverso.

```text
run(Add "1. e4 e5")  run(Highlight f7)  run(Add "2. Cf3")
   anotaciones: [1. e4 e5, 2. Cf3]   casillas: {f7}
undoLast() → anotaciones: [1. e4 e5]   casillas: {f7}
undoLast() → anotaciones: [1. e4 e5]   casillas: {}
```

Ojo: si se resalta una casilla que **ya estaba resaltada**, deshacer esa acción no debe quitarla.
Deshacer sin historial no debe lanzar errores.

## 🧩 Ejercicio 3 – Pruebas unitarias (2 puntos)

La interfaz `CourseFeeCalculator` (paquete `...academy.fees`) calcula lo que paga un alumno por un curso:

```java
double calculateFee(Course course, int previousCourses, boolean isYouth);
```

1. Se parte del precio del curso.
2. Si `previousCourses >= 3` → **10 %** de descuento por fidelidad.
3. Si `isYouth` **y** el curso es `BEGINNER` → **20 %** adicional **sobre el precio ya descontado** (encadenado).
4. Si el precio es `null` o `previousCourses < 0` → `IllegalArgumentException`.

```text
precio 100, previousCourses 3, joven, BEGINNER → 100 × 0.9 × 0.8 = 72  (¡no 70!)
```

Se proporcionan seis implementaciones: una correcta y cinco con errores. Completa
`CourseFeeCalculatorTest` (en `src/test/java/.../academy/fees`). `Test3` ejecutará tus pruebas contra cada
implementación: con la correcta **todas deben pasar** y con cada defectuosa **al menos una debe fallar**.
Usa el atributo `calculator` como SUT y `createCourse(...)` para crear cursos. Sin mocks, sin Spring, sin
tests parametrizados.

## 🧩 Ejercicio 4 – Endpoint REST (2 puntos)

Implementa en `CoachController` un endpoint `GET`:

```
/api/v1/coaches/{id}/courses
```

que devuelva los cursos del entrenador **ordenados por fecha de inicio ascendente** (usa `AcademyService`)
con este formato (ejemplo para el coach 2):

```json
[
  { "title": "Aperturas para principiantes", "level": "BEGINNER",     "numStudents": 3 },
  { "title": "Mates elementales",            "level": "BEGINNER",     "numStudents": 5 },
  { "title": "Defensa siciliana",            "level": "INTERMEDIATE", "numStudents": 0 }
]
```

Requisitos:
- Solo accesible para usuarios `ADMIN`; un `PLAYER` debe recibir `403`.
- Si el entrenador no existe → `404`. Si existe pero no tiene cursos → `200` con `[]`.

## 🧩 Ejercicio 5 – Componente React (2 puntos)

Implementa `frontend/src/academy/CoachCourses.jsx`. Recibe la propiedad `coachId` y hace un `GET` a
`/api/v1/coaches/{coachId}/courses` con `fetch`. Debe mostrar:

- Un desplegable `<select aria-label="level-filter">` con las opciones de valor `ALL`, `BEGINNER`,
  `INTERMEDIATE` y `ADVANCED` (en ese orden). Por defecto `ALL`.
- Una tabla `<table aria-label="courses">` con cabeceras `Título`, `Nivel`, `Alumnos` y una fila por
  curso **del nivel seleccionado** (todos si es `ALL`). El filtrado se hace en el cliente.
- Si el entrenador no tiene cursos, en lugar del desplegable y la tabla, el texto `Este entrenador no tiene cursos`.

```text
[ Todos ▾ ]
┌──────────────────────────────┬──────────────┬─────────┐
│ Título                       │ Nivel        │ Alumnos │
├──────────────────────────────┼──────────────┼─────────┤
│ Aperturas para principiantes │ BEGINNER     │ 3       │
│ Mates elementales            │ BEGINNER     │ 5       │
│ Defensa siciliana            │ INTERMEDIATE │ 0       │
└──────────────────────────────┴──────────────┴─────────┘
```

---
<div align="center"><b>Diseño y Pruebas I · Simulacro del Control Check 2</b></div>
