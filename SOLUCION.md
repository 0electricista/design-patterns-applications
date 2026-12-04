# ✅ Solución comentada · Simulacro #3 (Tienda)

## Ejercicio 1 – JPQL
```sql
SELECT l.order.buyer FROM OrderLine l
WHERE l.order.status IN ?1
GROUP BY l.order.buyer
HAVING SUM(l.quantity * l.unitPrice) >= ?2
ORDER BY SUM(l.quantity * l.unitPrice) DESC
```
- `IN ?1` con un parámetro `List<OrderStatus>`.
- Se agrupa por comprador y se puede usar aritmética dentro de `SUM`.

## Ejercicio 2 – Patrones
| Requisito | Pista en el enunciado | Patrón | Roles |
|---|---|---|---|
| A. Ciclo de vida | el objeto **reacciona distinto según su situación**, transiciones, evitar `switch` | **State** | `OrderProcess` = Context · `OrderState` = State · `CartState`, `PaidState`… = ConcreteState |
| B. Packs | elementos que contienen **elementos del mismo tipo** (árbol), tratarlos **de forma uniforme** | **Composite** | `CatalogItem` = Component · `SingleProduct` = Leaf · `ProductPack` = Composite |

```text
State: el estado decide la transición           Composite: la operación se propaga por el árbol
  CartState.pay(order) → order.setState(new PaidState())    ProductPack.getPrice() = Σ hijos.getPrice() × 0.9
  ShippedState.cancel(order) → IllegalStateException        SingleProduct.getPrice() = price
```
Diferencia con Strategy: en State **son los propios estados** quienes cambian el estado del contexto.

## Ejercicio 3 – Pruebas
| Implementación | Test que la detecta |
|---|---|
| OffByOne (`>=`) | `reserveAllStock` (**valor límite**: reservar justo todo) |
| NoDecrement | `reserveDecrementsStock` (comprobar el stock final) |
| AcceptsZero | `zeroQuantityThrows` |
| DecrementsBeforeCheck | `reserveMoreThanStockThrowsAndKeepsStock` (el stock debe quedar intacto) |
| AlwaysOutOfStock | `reserveDecrementsStock` (la excepción hace fallar el test) |

## Ejercicio 4 – REST
⚠️ **Trampa**: el `ExceptionHandlerController` del proyecto tiene un `@ExceptionHandler(Exception.class)` que
convierte cualquier excepción no prevista (incluida `ResponseStatusException`) en un **500**. Por eso los
`400` y `409` se devuelven directamente con `ResponseEntity.badRequest()` / `ResponseEntity.status(CONFLICT)`.
El `404` sí funciona con `ResourceNotFoundException`, que tiene su propio handler.

Orden de comprobaciones: existencia (404) → estado del pedido (409) → cantidad/stock (400) → guardar.
Seguridad: `.requestMatchers(HttpMethod.POST, "/api/v1/orders/*/lines").hasAuthority(PLAYER)`.

## Ejercicio 5 – React
Tras el `DELETE`, si `response.ok`, actualizamos el estado con `lines.filter(l => l.id !== lineId)`.
El total se **calcula** en cada render con `reduce`, así se actualiza solo.
