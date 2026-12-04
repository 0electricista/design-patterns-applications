# 🧩 Simulacro Control Check 2 · #3 — Tienda de material de ajedrez

> Simulacro de práctica con el formato del Control Check 2 de DP1 (curso 2026/27):
> **5 ejercicios independientes de 2 puntos cada uno**. Rama del enunciado: `simulacro-3`.
> La solución está en la rama `simulacro-3-solucion` (¡no la mires hasta terminar!).

## 🧾 Enunciado

La aplicación incorpora una **tienda online** de material de ajedrez. Los productos (`Product`) tienen
nombre, categoría (`ProductCategory`: `BOARD`, `CLOCK`, `BOOK`, `SOFTWARE`), precio y stock. Los usuarios
hacen pedidos (`PurchaseOrder`) con una fecha y un estado (`OrderStatus`: `CART`, `PAID`, `SHIPPED`,
`DELIVERED`, `CANCELLED`). Cada pedido tiene líneas (`OrderLine`) con un producto, una cantidad y el
precio unitario que tenía el producto al añadirlo.

```text
┌───────────────┐ 1   0..* ┌──────────────────────┐ 0..*     1 ┌─────────────────────────┐ 0..*   1 ┌──────────┐
│    Product    │◄─────────│      OrderLine       │───────────►│      PurchaseOrder      │─────────►│   User   │
├───────────────┤ product  ├──────────────────────┤   order    ├─────────────────────────┤  buyer   ├──────────┤
│ name          │          │ quantity: Integer    │            │ orderDate: LocalDate    │          │ username │
│ category      │          │ unitPrice: Double    │            │ status: OrderStatus     │          └──────────┘
│ price: Double │          └──────────────────────┘            └─────────────────────────┘
│ stock: Integer│
└───────────────┘
```

Las entidades ya están mapeadas y `data.sql` contiene los datos (sección *Simulacro CC2 #3*). El código
está en el paquete `es.us.dp1.teachers.chess.shop`.

### Datos de prueba (resumen)

| Producto | Precio | Stock |
|---|---|---|
| 1 Tablero de torneo | 35 | 20 |
| 2 Reloj digital DGT | 60 | 5 |
| 3 Mi sistema | 25 | 12 |
| 4 Piezas Staunton | 45 | **0** |
| 5 Software de analisis | 80 | 100 |
| 6 Manual de finales | 30 | 3 |

| Pedido | Comprador | Estado | Líneas (producto × cantidad × precio) | Importe |
|---|---|---|---|---|
| 1 | player1 | DELIVERED | 1×1×35 + 3×2×25 | 85 |
| 2 | player1 | PAID | 2×1×60 | 60 |
| 3 | player2 | CANCELLED | 5×1×80 | 80 |
| 4 | player3 | SHIPPED | 5×1×80 + 6×1×30 | 110 |
| 5 | player4 | CART | 2×2×60 | 120 |
| 6 | player2 | DELIVERED | 1×2×35 | 70 |
| 7 | player5 | PAID | 3×1×25 | 25 |

## 🧪 Instrucciones

| Ejercicio | Qué se pide | Pruebas que lo corrigen |
|---|---|---|
| 1 | Consulta JPQL | `src/test/java/.../Test1.java` |
| 2 | Patrones de diseño + jpatterns | `src/test/java/.../Test2.java` |
| 3 | Pruebas unitarias | `src/test/java/.../Test3.java` (ejecuta **tus** pruebas) |
| 4 | Endpoint REST | `src/test/java/.../Test4.java` |
| 5 | Componente React | `frontend/src/shop/ShoppingCart.test.jsx` |

```bash
./mvnw test -Dtest='Test*'                       # backend (ejercicios 1-4)
cd frontend && npm install && npm test           # frontend (ejercicio 5)
```

Tu nota en cada ejercicio es proporcional al porcentaje de pruebas que pasan. No cambies firmas de
métodos ni modifiques las pruebas. Un proyecto que no compila o no arranca obtiene un 0.

---

## 🧩 Ejercicio 1 – Consulta JPQL (2 puntos)

Modifica la consulta del método `findTopBuyers` de `PurchaseOrderRepository`:

```java
List<User> findTopBuyers(List<OrderStatus> statuses, Double minSpent);
```

Debe devolver los usuarios cuyo **gasto total** (suma de `quantity × unitPrice` de las líneas) en pedidos
**cuyo estado está en `statuses`** es **mayor o igual que `minSpent`**, ordenados por **gasto descendente**.

```text
statuses = [PAID, SHIPPED, DELIVERED], minSpent = 50
  player1 → pedidos 1 (85) + 2 (60) = 145 ✅
  player3 → pedido 4 = 110 ✅
  player2 → pedido 6 = 70 ✅   (el 3 está CANCELLED y no cuenta)
  player5 → pedido 7 = 25 ❌
Resultado: [player1, player3, player2]
```

Además, crea en `ShopService` el método `getTopBuyers(List<OrderStatus> statuses, Double minSpent)` que
delegue en el repositorio.

## 🧩 Ejercicio 2 – Patrones de diseño (2 puntos)

Completa las clases de los paquetes `...shop.lifecycle` y `...shop.catalog`. Para cada requisito,
**elige el patrón visto en clase más adecuado**, impleméntalo y **anota cada clase/interfaz con su rol**
usando las anotaciones de [jpatterns](https://github.com/jexp/jpatterns/tree/master/src/test/java/org/jpatterns/gof).

**Requisito A – Ciclo de vida de un pedido.** Un `OrderProcess` reacciona de forma distinta a
`pay()`, `ship()`, `deliver()` y `cancel()` según la situación en la que se encuentre, y queremos
**evitar un `switch`/`if` gigante** sobre el estado: cada situación (`CartState`, `PaidState`,
`ShippedState`, `DeliveredState`, `CancelledState`, todas implementan `OrderState`) decide qué hacer y
a qué situación se pasa. `getStatusName()` devuelve `CART`, `PAID`, `SHIPPED`, `DELIVERED` o `CANCELLED`.

```text
            pay()            ship()             deliver()
  CART ───────────► PAID ───────────► SHIPPED ───────────► DELIVERED
    │                 │
    │ cancel()        │ cancel()
    ▼                 ▼
 CANCELLED ◄──────────┘
```

Un pedido nuevo empieza en `CART`. Cualquier transición que no aparezca en el diagrama lanza
`IllegalStateException` y **no cambia** el estado.

**Requisito B – Packs de productos.** El catálogo (`CatalogItem`) contiene productos sueltos
(`SingleProduct`) y packs (`ProductPack`). Un pack puede contener productos sueltos **y otros packs**, y
queremos tratarlos a todos de forma uniforme:

- `getPrice()` de un pack = suma de los precios de sus elementos **× 0,9** (10 % de descuento por pack).
- `countProducts()` = número de productos sueltos que contiene (en cualquier nivel). Un `SingleProduct` cuenta 1.
- `ProductPack` permite `add(item)`, `remove(item)` y `getItems()`.

```text
Kit completo                         → (85,5 + 25) × 0,9 = 99,45 €   3 productos
 ├── Kit torneo                      → (35 + 60) × 0,9 = 85,5 €
 │    ├── Tablero de torneo  35 €
 │    └── Reloj digital DGT  60 €
 └── Mi sistema              25 €
```

## 🧩 Ejercicio 3 – Pruebas unitarias (2 puntos)

La interfaz `StockManager` (paquete `...shop.stock`) reserva unidades de un producto:

```java
void reserve(Product product, int quantity) throws OutOfStockException;
```

1. Si `quantity <= 0` → `IllegalArgumentException` (el stock no cambia).
2. Si `quantity` es **mayor** que el stock → `OutOfStockException` y el stock **no cambia**.
3. En otro caso, el stock baja exactamente `quantity` unidades (se puede reservar todo, quedando a 0).

Se proporcionan seis implementaciones: una correcta y cinco con errores. Completa `StockManagerTest` (en
`src/test/java/.../shop/stock`). `Test3` ejecutará tus pruebas contra cada implementación: con la
correcta **todas deben pasar** y con cada defectuosa **al menos una debe fallar**. Usa el atributo
`manager` como SUT y `createProduct(stock)` para crear productos. Sin mocks, sin Spring, sin tests
parametrizados.

> 💡 No basta con comprobar que se lanza la excepción: comprueba también **cómo queda el stock** después.

## 🧩 Ejercicio 4 – Endpoint REST (2 puntos)

Implementa en `OrderLineController` un endpoint `POST`:

```
/api/v1/orders/{orderId}/lines
```

que reciba en el cuerpo `{"productId": 1, "quantity": 2}`, añada la línea al pedido (con el precio
actual del producto como `unitPrice`), **descuente el stock del producto** y devuelva `201 (CREATED)` con:

```json
{ "id": 100, "orderId": 5, "productName": "Tablero de torneo", "quantity": 2, "unitPrice": 35.0, "subtotal": 70.0 }
```

Requisitos (usa `ShopService`):

| Situación | Código |
|---|---|
| Pedido o producto inexistente | `404` |
| El pedido no está en estado `CART` | `409 (CONFLICT)` |
| `quantity <= 0` o mayor que el stock disponible | `400` (y el stock no cambia) |
| Usuario sin autoridad `PLAYER` (p. ej. `ADMIN`) | `403` |

> ⚠️ Revisa cómo trata `ExceptionHandlerController` las excepciones antes de decidir cómo devolver cada código.

## 🧩 Ejercicio 5 – Componente React (2 puntos)

Implementa `frontend/src/shop/ShoppingCart.jsx`. Recibe la propiedad `orderId` y hace un `GET` a
`/api/v1/orders/{orderId}/lines` con `fetch` (devuelve una lista de líneas con `id`, `productName`,
`quantity`, `unitPrice` y `subtotal`). Debe mostrar:

- Un título `<h2>` con el texto `Carrito del pedido <orderId>`.
- Una tabla `<table aria-label="cart">` con cabeceras `Producto`, `Cantidad`, `Subtotal`, `Acciones`, y una
  fila por línea. El subtotal se muestra con 2 decimales y el símbolo € (`120.00 €`).
- En cada fila, un botón `Eliminar` con `aria-label="remove-<id de la línea>"` que envía un `DELETE` a
  `/api/v1/orders/{orderId}/lines/{lineId}` y, si la respuesta es correcta, quita la fila **sin recargar**.
- Un párrafo `Total: <suma de subtotales con 2 decimales> €`, que se actualiza al eliminar líneas.
- Si no hay líneas, el texto `El carrito está vacío` en lugar de la tabla.

```text
Carrito del pedido 5
┌───────────────────┬──────────┬──────────┬────────────┐
│ Producto          │ Cantidad │ Subtotal │ Acciones   │
├───────────────────┼──────────┼──────────┼────────────┤
│ Reloj digital DGT │ 2        │ 120.00 € │ [Eliminar] │
│ Tablero de torneo │ 1        │ 35.00 €  │ [Eliminar] │
└───────────────────┴──────────┴──────────┴────────────┘
Total: 155.00 €
```

---
<div align="center"><b>Diseño y Pruebas I · Simulacro del Control Check 2</b></div>
