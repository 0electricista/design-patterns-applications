# ✅ Solución comentada · Simulacro #1 (Torneos)

## Ejercicio 1 – JPQL
```sql
SELECT r.tournament FROM Registration r
WHERE r.tournament.startDate >= ?1
GROUP BY r.tournament
HAVING AVG(r.eloAtRegistration) > ?2
ORDER BY AVG(r.eloAtRegistration) DESC
```
- Partimos de `Registration` (no de `Tournament`) porque el ELO está en la inscripción: así los torneos
  sin inscritos desaparecen solos.
- `WHERE` filtra filas **antes** de agrupar; `HAVING` filtra **grupos** (necesario para `AVG`).

## Ejercicio 2 – Patrones
| Requisito | Pista en el enunciado | Patrón | Roles |
|---|---|---|---|
| A. Reparto de la bolsa | "cambiar la forma de reparto **en tiempo de ejecución** sin tocar `PrizeCalculator`" | **Strategy** | `PrizeDistribution` = Strategy · `WinnerTakesAll/Podium/EqualSplit` = ConcreteStrategy · `PrizeCalculator` = Context |
| B. Bonificaciones | "se acumulan **en cualquier orden y combinación** sin una subclase por combinación" | **Decorator** | `Prize` = Component · `BasePrize` = ConcreteComponent · `PrizeBonus` = Decorator · `SponsorBonus/YouthBonus` = ConcreteDecorator |

```text
YouthBonus ──envuelve──► SponsorBonus ──envuelve──► BasePrize(100)
getAmount():  (100 × 1.10) + 50 = 160
```
¿Por qué no State en A? En State es el **propio objeto** quien cambia de estado según sus transiciones;
aquí es el **cliente** quien elige el algoritmo desde fuera → Strategy.

## Ejercicio 3 – Pruebas
Cada implementación defectuosa cae con un test concreto (ver `RegistrationValidatorTest`):

| Implementación | Test que la detecta | Idea |
|---|---|---|
| AlwaysReject | `validRegistrationIsAccepted` | caso feliz |
| NeverReject | cualquier `...IsRejected` | casos de error |
| IgnoreStatus | `ongoingTournamentIsRejected` | condición 1 |
| OffByOneCapacity | `fullTournamentIsRejected` (8 de 8) | **valor límite** de plazas |
| SameDayAllowed | `registrationOnStartDateIsRejected` | **valor límite** de fecha |

## Ejercicio 4 – REST
- DTO `TournamentSummaryDTO` (record) para controlar exactamente el JSON.
- `ResourceNotFoundException` → el `ExceptionHandlerController` del proyecto la convierte en `404`.
- Seguridad: `.requestMatchers(HttpMethod.GET, "/api/v1/tournaments/*/summary").hasAnyAuthority(ADMIN, PLAYER)`
  **antes** del `anyRequest().denyAll()`.

## Ejercicio 5 – React
`useEffect` + `fetch` → si `!response.ok` lanzamos un error y pintamos solo el `<div role="alert">`.
Fíjate en `aria-label="players"`: es lo que permite al test encontrar la lista por su nombre accesible.
