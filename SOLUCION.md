# ✅ Solución comentada · Simulacro #2 (Academia)

## Ejercicio 1 – JPQL
```sql
SELECT c FROM Course c
WHERE c.level = ?1 AND c.coach.hourlyRate <= ?2 AND SIZE(c.students) >= ?3
ORDER BY SIZE(c.students) DESC
```
`SIZE(...)` cuenta los elementos de una colección (`@ManyToMany`) sin necesidad de `JOIN` + `GROUP BY`.
La alternativa equivalente con `LEFT JOIN c.students s GROUP BY c HAVING COUNT(s) >= ?3` también vale,
pero ojo: con `JOIN` (sin `LEFT`) perderías el curso 7, que tiene 0 alumnos.

## Ejercicio 2 – Patrones
| Requisito | Pista en el enunciado | Patrón | Roles |
|---|---|---|---|
| A. Planes | "construir **paso a paso**", "**representaciones distintas** con el **mismo proceso**", planes predefinidos | **Builder** (con Director) | `TrainingPlan` = Product · `TrainingPlanBuilder` = Builder · `Online/InPerson...Builder` = ConcreteBuilder · `TrainingPlanDirector` = Director |
| B. Pizarra | acciones que se **ejecutan y se deshacen**, **historial** | **Command** | `BoardAction` = Command · `AddAnnotation/HighlightSquareAction` = ConcreteCommand · `LessonRecorder` = Invoker · `AnalysisBoard` = Receiver |

```text
Director.makeIntensivePlan(builder)          LessonRecorder (pila de acciones)
  reset("Intensivo")                          run(A) → push A        undoLast() → pop C → C.undo()
  setDuration(4, 5)                           run(B) → push B        undoLast() → pop B → B.undo()
  addTactics() ... addFinalTournament()       run(C) → push C
builder.getResult() → 4×5×10 + 50 = 250 €
```
Detalle clave de Command: `HighlightSquareAction` **guarda si cambió algo** al ejecutarse para que `undo()`
sea exacto (si la casilla ya estaba resaltada, deshacer no la quita).

## Ejercicio 3 – Pruebas
| Implementación | Test que la detecta |
|---|---|
| NoLoyaltyDiscount | `loyaltyDiscountWithExactlyThreeCourses` |
| WrongLoyaltyThreshold (`> 3`) | `loyaltyDiscountWithExactlyThreeCourses` (**valor límite** 3) |
| YouthDiscountAnyLevel | `noYouthDiscountOnOtherLevels` |
| AdditiveDiscounts (70 en vez de 72) | `discountsAreChained` |
| NoValidation | `negativePreviousCoursesThrows` / `nullPriceThrows` |

Con `double` usa siempre `assertEquals(esperado, real, DELTA)`.

## Ejercicio 4 – REST
Primero comprobamos que el coach existe (si no, `ResourceNotFoundException` → 404) y después mapeamos
cada curso a un `CourseSummaryDTO`. Seguridad: `.requestMatchers(HttpMethod.GET, "/api/v1/coaches/*/courses").hasAuthority(ADMIN)`.

## Ejercicio 5 – React
El filtro es **estado local** (`useState("ALL")`) y la lista visible se **deriva** en cada render
(`courses.filter(...)`): no hace falta volver a llamar a la API ni guardar la lista filtrada en otro estado.
