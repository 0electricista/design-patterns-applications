# 🧩 Simulacro Control Check 2 · #1 — Torneos de ajedrez

> Simulacro de práctica con el formato del Control Check 2 de DP1 (curso 2026/27):
> **5 ejercicios independientes de 2 puntos cada uno**. Rama del enunciado: `simulacro-1`.
> La solución está en la rama `simulacro-1-solucion` (¡no la mires hasta terminar!).

## 🧾 Enunciado

Vamos a añadir a la aplicación de ajedrez la **gestión de torneos**. Un torneo (`Tournament`) tiene un
nombre, una ciudad, una fecha de inicio, un número máximo de jugadores, una cuota de inscripción y un
estado (`TournamentStatus`: `OPEN`, `ONGOING`, `FINISHED`). Los jugadores (`User`) se inscriben en los
torneos mediante inscripciones (`Registration`), en las que se guarda la fecha de inscripción y el ELO
del jugador en ese momento.

```text
┌──────────────────────────┐ 1        0..* ┌─────────────────────────────┐ 0..*        1 ┌──────────┐
│        Tournament        │◄──────────────│        Registration         │──────────────►│   User   │
├──────────────────────────┤  tournament   ├─────────────────────────────┤    player     ├──────────┤
│ name: String             │               │ registrationDate: LocalDate │               │ username │
│ startDate: LocalDate     │               │ eloAtRegistration: Integer  │               └──────────┘
│ city: String             │               └─────────────────────────────┘
│ maxPlayers: Integer      │
│ entryFee: Double         │
│ status: TournamentStatus │
└──────────────────────────┘
```

Todas las entidades ya están mapeadas y el script `data.sql` ya contiene los datos (sección
*Simulacro CC2 #1*). Todo el código está en el paquete `es.us.dp1.teachers.chess.tournament`.

### Datos de prueba (resumen)

| id | Torneo | Inicio | Ciudad | Plazas | Cuota | Estado | Inscritos (ELO) | ELO medio |
|---|---|---|---|---|---|---|---|---|
| 1 | Sevilla Open 2026 | 2026-03-14 | Sevilla | 8 | 20 € | FINISHED | player1 (1850), player2 (1720), player3 (2010), player4 (1600) | 1795 |
| 2 | Torneo Blitz Triana | 2026-05-02 | Sevilla | 6 | 10 € | FINISHED | player1 (1860), player5 (1500), player6 (1450) | 1603,3 |
| 3 | Memorial Capablanca | 2026-09-20 | Madrid | 10 | 35 € | ONGOING | player2 (1730), player3 (2020), player7 (2100), player8 (1980), player9 (1900) | 1946 |
| 4 | Copa Navidad Express | 2026-12-20 | Cadiz | 4 | 15 € | OPEN | player1 (1875), player3 (2030), player10 (1400) | 1768,3 |
| 5 | Gran Prix Andalucia | 2027-02-10 | Malaga | 12 | 50 € | OPEN | player3 (2040), player7 (2110) | 2075 |
| 6 | Torneo Escolar Huelva | 2027-04-05 | Huelva | 16 | 0 € | OPEN | — | — |

## 🧪 Instrucciones

Cada ejercicio se corrige con pruebas automáticas. Tu nota en cada ejercicio es proporcional al
porcentaje de pruebas que pasan.

| Ejercicio | Qué se pide | Pruebas que lo corrigen |
|---|---|---|
| 1 | Consulta JPQL | `src/test/java/.../Test1.java` |
| 2 | Patrones de diseño + jpatterns | `src/test/java/.../Test2.java` |
| 3 | Pruebas unitarias | `src/test/java/.../Test3.java` (ejecuta **tus** pruebas) |
| 4 | Endpoint REST | `src/test/java/.../Test4.java` |
| 5 | Componente React | `frontend/src/tournament/TournamentSummary.test.jsx` |

```bash
./mvnw test -Dtest='Test*'                       # backend (ejercicios 1-4)
cd frontend && npm install && npm test           # frontend (ejercicio 5)
```

### ⚠️ Notas importantes
1. **No cambies** nombres de clases, métodos, tipos de retorno ni parámetros que aparecen en el enunciado.
2. **No modifiques** las pruebas `Test1`…`Test4` ni el test del frontend.
3. Un proyecto que **no compila o no arranca Spring** obtiene un 0.
4. Para practicar de verdad: intenta decidir los patrones del ejercicio 2 **sin mirar `Test2.java`**.

---

## 🧩 Ejercicio 1 – Consulta JPQL (2 puntos)

Modifica la consulta asociada al método `findTournamentsWithAverageEloAbove` de `TournamentRepository`:

```java
List<Tournament> findTournamentsWithAverageEloAbove(LocalDate from, Double minElo);
```

Debe devolver los torneos que **empiezan en la fecha `from` o después** y cuyo **ELO medio de los
jugadores inscritos** (`eloAtRegistration`) es **estrictamente mayor** que `minElo`, **ordenados por
ELO medio descendente**. Los torneos sin inscripciones no deben aparecer.

Ejemplo con `from = 2026-09-20` y `minElo = 1700`:

```text
Torneos con startDate >= 2026-09-20 → 3, 4, 5, 6
ELO medio:  5 → 2075 ✅   3 → 1946 ✅   4 → 1768,3 ✅   6 → (sin inscritos) ❌
Resultado (orden): [Gran Prix Andalucia, Memorial Capablanca, Copa Navidad Express]
```

Además, crea en `TournamentService` el método `getTournamentsWithAverageEloAbove(LocalDate from, Double minElo)`
que delegue en el repositorio y devuelva su resultado.

## 🧩 Ejercicio 2 – Patrones de diseño (2 puntos)

En el paquete `es.us.dp1.teachers.chess.tournament.prizes` se proporcionan las clases e interfaces
(vacías) que hay que completar. Para cada requisito, **elige el patrón de diseño visto en clase más
adecuado**, impleméntalo y **anota cada clase/interfaz con el rol que desempeña** usando las
anotaciones de la librería [jpatterns](https://github.com/jexp/jpatterns/tree/master/src/test/java/org/jpatterns/gof)
(por ejemplo `@XxxPattern.Rol`). Las anotaciones forman parte de la corrección.

**Requisito A – Reparto de la bolsa de premios.** La organización reparte la bolsa (`pot`) entre los
primeros clasificados de distintas formas, y quiere poder **cambiar la forma de reparto de un torneo en
tiempo de ejecución sin modificar la clase que calcula los premios** (`PrizeCalculator`):

| Forma de reparto | Clase | `distribute(1000)` |
|---|---|---|
| El ganador se lo lleva todo | `WinnerTakesAllDistribution` | `[1000]` |
| Podio 50 % / 30 % / 20 % | `PodiumDistribution` | `[500, 300, 200]` |
| A partes iguales entre los `n` primeros | `EqualSplitDistribution(n)` | con n=4: `[250, 250, 250, 250]` |

`PrizeCalculator` recibe la forma de reparto en el constructor, permite cambiarla con
`setDistribution(...)` y la usa en `calculatePrizes(pot)`.

**Requisito B – Bonificaciones acumulables.** A un premio individual (`Prize`) se le pueden añadir
bonificaciones que se **acumulan en cualquier orden y combinación**, sin crear una subclase por cada
combinación posible. Todas las bonificaciones heredan de la clase abstracta `PrizeBonus`:

| Clase | `getAmount()` | `getDescription()` |
|---|---|---|
| `BasePrize(amount)` | `amount` | `"Premio base"` |
| `SponsorBonus(prize)` | importe del premio envuelto **+10 %** | descripción del envuelto + `" + patrocinador"` |
| `YouthBonus(prize)` | importe del premio envuelto **+50 €** | descripción del envuelto + `" + juventud"` |

```text
new YouthBonus(new SponsorBonus(new BasePrize(100)))  → 100 × 1.10 + 50 = 160 €  "Premio base + patrocinador + juventud"
new SponsorBonus(new YouthBonus(new BasePrize(100)))  → (100 + 50) × 1.10 = 165 €
```

## 🧩 Ejercicio 3 – Pruebas unitarias (2 puntos)

La interfaz `RegistrationValidator` (paquete `...tournament.validation`) decide si un jugador puede
inscribirse en un torneo:

```java
void validate(Tournament tournament, int currentRegistrations, LocalDate registrationDate)
        throws InvalidRegistrationException;
```

Debe lanzar `InvalidRegistrationException` si se cumple **alguna** de estas condiciones, y no lanzar
nada en cualquier otro caso:
1. El torneo **no** está en estado `OPEN`.
2. El torneo está completo: `currentRegistrations >= maxPlayers`.
3. La fecha de inscripción **no es estrictamente anterior** a la fecha de inicio del torneo.

Se proporcionan **seis implementaciones**: una correcta y cinco con errores. Completa la clase
`RegistrationValidatorTest` (en `src/test/java/.../tournament/validation`) con los métodos de prueba que
consideres necesarios. `Test3` ejecutará tus pruebas contra cada implementación: con la correcta **todas
deben pasar** y con cada implementación defectuosa **al menos una debe fallar**.

Usa el atributo `validator` como sujeto bajo prueba y el método `createTournament(...)` para crear
torneos. **No uses mocks, ni anotaciones de Spring, ni tests parametrizados**; los métodos `@Test` no
deben tener parámetros.

> 💡 Piensa en los **valores límite**: ¿qué pasa si quedan 0 plazas exactamente? ¿Y si te inscribes el mismo día del inicio?

## 🧩 Ejercicio 4 – Endpoint REST (2 puntos)

Implementa en `TournamentController` un endpoint que responda a peticiones `GET` en:

```
/api/v1/tournaments/{id}/summary
```

Debe usar `TournamentService` y devolver un JSON con este formato (ejemplo para el torneo 1):

```json
{
  "tournamentName": "Sevilla Open 2026",
  "city": "Sevilla",
  "status": "FINISHED",
  "numPlayers": 4,
  "players": ["player1", "player2", "player3", "player4"],
  "collectedFees": 80.0
}
```

donde `players` son los `username` de los inscritos y `collectedFees = numPlayers × entryFee`.

Requisitos:
- Solo accesible para usuarios con autoridad `ADMIN` o `PLAYER` (configúralo en `SecurityConfiguration`).
  Un usuario no autenticado debe recibir `401`.
- Si el torneo no existe, debe devolver `404 (NOT_FOUND)`.

## 🧩 Ejercicio 5 – Componente React (2 puntos)

Implementa el componente `frontend/src/tournament/TournamentSummary.jsx`. Recibe la propiedad `id` y hace
una petición `GET` a `/api/v1/tournaments/{id}/summary` usando `fetch`. Tras la llamada debe mostrar:

- El nombre del torneo como título `<h1>`.
- Un párrafo `Ciudad: <city>` y otro `Estado: <status>`.
- Una lista no ordenada `<ul aria-label="players">` con un `<li>` por jugador.
  Si no hay jugadores, en lugar de la lista muestra el texto `No hay jugadores inscritos`.
- Un párrafo `Recaudación: <collectedFees con 2 decimales> €` (p. ej. `Recaudación: 80.00 €`).
- Si la respuesta no es correcta (p. ej. 404), **solo** un `<div role="alert">` con el texto `Torneo no encontrado`.

```text
┌─────────────────────────────┐
│ Sevilla Open 2026     (h1)  │
│ Ciudad: Sevilla             │
│ Estado: FINISHED            │
│  • player1                  │
│  • player2                  │
│  • player3                  │
│  • player4                  │
│ Recaudación: 80.00 €        │
└─────────────────────────────┘
```

---
<div align="center"><b>Diseño y Pruebas I · Simulacro del Control Check 2</b></div>
