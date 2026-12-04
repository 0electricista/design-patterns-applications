package es.us.dp1.teachers.chess.shop.stock;

import org.junit.jupiter.api.Test;

import es.us.dp1.teachers.chess.shop.Product;
import es.us.dp1.teachers.chess.shop.ProductCategory;

public class StockManagerTest {

    // Este es el sujeto bajo prueba (SUT). NO modifique esta línea.
    StockManager manager = new ValidStockManager();

    // Implemente tantos métodos de prueba como considere necesarios
    @Test
    public void someTest() {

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
