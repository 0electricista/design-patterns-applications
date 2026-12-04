package es.us.dp1.teachers.chess.shop.stock;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import es.us.dp1.teachers.chess.shop.Product;
import es.us.dp1.teachers.chess.shop.ProductCategory;

public class StockManagerTest {

    // Este es el sujeto bajo prueba (SUT). NO modifique esta línea.
    StockManager manager = new ValidStockManager();

    // Caso normal: el stock baja exactamente en quantity (detecta NoDecrement y AlwaysOutOfStock)
    @Test
    public void reserveDecrementsStock() throws OutOfStockException {
        Product p = createProduct(10);
        manager.reserve(p, 3);
        assertEquals(7, p.getStock());
    }

    // Valor límite: reservar todo el stock (detecta OffByOne)
    @Test
    public void reserveAllStock() throws OutOfStockException {
        Product p = createProduct(5);
        manager.reserve(p, 5);
        assertEquals(0, p.getStock());
    }

    // Más de lo disponible: excepción y stock intacto (detecta DecrementsBeforeCheck)
    @Test
    public void reserveMoreThanStockThrowsAndKeepsStock() {
        Product p = createProduct(5);
        assertThrows(OutOfStockException.class, () -> manager.reserve(p, 6));
        assertEquals(5, p.getStock());
    }

    // Cantidad 0 o negativa (detecta AcceptsZero)
    @Test
    public void zeroQuantityThrows() {
        Product p = createProduct(5);
        assertThrows(IllegalArgumentException.class, () -> manager.reserve(p, 0));
        assertEquals(5, p.getStock());
    }

    @Test
    public void negativeQuantityThrows() {
        Product p = createProduct(5);
        assertThrows(IllegalArgumentException.class, () -> manager.reserve(p, -2));
    }

    // Este método NO debe modificarse
    public void setManager(StockManager manager) {
        this.manager = manager;
    }

    // Método auxiliar para crear productos fácilmente en sus pruebas
    private Product createProduct(int stock) {
        Product p = new Product();
        p.setName("Producto de prueba");
        p.setCategory(ProductCategory.BOARD);
        p.setPrice(10.0);
        p.setStock(stock);
        return p;
    }
}
