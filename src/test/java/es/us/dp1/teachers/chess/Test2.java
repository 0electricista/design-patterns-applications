package es.us.dp1.teachers.chess;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.annotation.Annotation;

import org.jpatterns.gof.CompositePattern;
import org.jpatterns.gof.StatePattern;
import org.junit.jupiter.api.Test;

import es.us.dp1.teachers.chess.shop.catalog.CatalogItem;
import es.us.dp1.teachers.chess.shop.catalog.ProductPack;
import es.us.dp1.teachers.chess.shop.catalog.SingleProduct;
import es.us.dp1.teachers.chess.shop.lifecycle.CancelledState;
import es.us.dp1.teachers.chess.shop.lifecycle.CartState;
import es.us.dp1.teachers.chess.shop.lifecycle.DeliveredState;
import es.us.dp1.teachers.chess.shop.lifecycle.OrderProcess;
import es.us.dp1.teachers.chess.shop.lifecycle.OrderState;
import es.us.dp1.teachers.chess.shop.lifecycle.PaidState;
import es.us.dp1.teachers.chess.shop.lifecycle.ShippedState;

public class Test2 {

    private static final double DELTA = 0.001;

    private void assertAnnotated(Class<?> type, Class<? extends Annotation> annotation) {
        assertNotNull(type.getAnnotation(annotation), "La clase/interfaz " + type.getSimpleName()
                + " debería estar anotada con @" + annotation.getEnclosingClass().getSimpleName() + "."
                + annotation.getSimpleName());
    }

    // ---------------- Requisito A: ciclo de vida del pedido ----------------

    @Test
    void test2LifecycleAnnotations() {
        assertAnnotated(OrderProcess.class, StatePattern.Context.class);
        assertAnnotated(OrderState.class, StatePattern.State.class);
        for (Class<?> c : new Class<?>[] { CartState.class, PaidState.class, ShippedState.class,
                DeliveredState.class, CancelledState.class })
            assertAnnotated(c, StatePattern.ConcreteState.class);
    }

    @Test
    void test2HappyPath() {
        OrderProcess order = new OrderProcess();
        assertEquals("CART", order.getStatusName());
        order.pay();
        assertEquals("PAID", order.getStatusName());
        order.ship();
        assertEquals("SHIPPED", order.getStatusName());
        order.deliver();
        assertEquals("DELIVERED", order.getStatusName());
    }

    @Test
    void test2CancelAllowedFromCartAndPaid() {
        OrderProcess o1 = new OrderProcess();
        o1.cancel();
        assertEquals("CANCELLED", o1.getStatusName());
        OrderProcess o2 = new OrderProcess();
        o2.pay();
        o2.cancel();
        assertEquals("CANCELLED", o2.getStatusName());
    }

    @Test
    void test2InvalidTransitionsThrow() {
        OrderProcess cart = new OrderProcess();
        assertThrows(IllegalStateException.class, cart::ship);
        assertThrows(IllegalStateException.class, cart::deliver);
        assertEquals("CART", cart.getStatusName(), "Una transición inválida no cambia el estado");

        OrderProcess shipped = new OrderProcess();
        shipped.pay();
        shipped.ship();
        assertThrows(IllegalStateException.class, shipped::cancel);
        assertThrows(IllegalStateException.class, shipped::pay);

        OrderProcess cancelled = new OrderProcess();
        cancelled.cancel();
        assertThrows(IllegalStateException.class, cancelled::pay);
        assertThrows(IllegalStateException.class, cancelled::cancel);
    }

    // ---------------- Requisito B: packs de productos ----------------

    @Test
    void test2CatalogAnnotations() {
        assertAnnotated(CatalogItem.class, CompositePattern.Component.class);
        assertAnnotated(SingleProduct.class, CompositePattern.Leaf.class);
        assertAnnotated(ProductPack.class, CompositePattern.Composite.class);
    }

    @Test
    void test2SingleProduct() {
        CatalogItem board = new SingleProduct("Tablero de torneo", 35);
        assertEquals("Tablero de torneo", board.getName());
        assertEquals(35.0, board.getPrice(), DELTA);
        assertEquals(1, board.countProducts());
    }

    @Test
    void test2NestedPacks() {
        ProductPack tournamentKit = new ProductPack("Kit torneo");
        tournamentKit.add(new SingleProduct("Tablero de torneo", 35));
        tournamentKit.add(new SingleProduct("Reloj digital DGT", 60));
        assertEquals(85.5, tournamentKit.getPrice(), DELTA);
        assertEquals(2, tournamentKit.countProducts());

        ProductPack fullKit = new ProductPack("Kit completo");
        fullKit.add(tournamentKit);
        fullKit.add(new SingleProduct("Mi sistema", 25));
        assertEquals("Kit completo", fullKit.getName());
        assertEquals(99.45, fullKit.getPrice(), DELTA);
        assertEquals(3, fullKit.countProducts());
        assertEquals(2, fullKit.getItems().size());
    }

    @Test
    void test2RemoveAndEmptyPack() {
        ProductPack pack = new ProductPack("Vacio");
        assertEquals(0.0, pack.getPrice(), DELTA);
        assertEquals(0, pack.countProducts());
        CatalogItem book = new SingleProduct("Manual de finales", 30);
        pack.add(book);
        assertEquals(27.0, pack.getPrice(), DELTA);
        pack.remove(book);
        assertEquals(0, pack.countProducts());
    }
}
