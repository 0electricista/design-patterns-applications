package es.us.dp1.teachers.chess.shop.stock;

import es.us.dp1.teachers.chess.shop.Product;

public class AcceptsZeroStockManager implements StockManager {

    @Override
    public void reserve(Product product, int quantity) throws OutOfStockException {
        if (quantity < 0)
            throw new IllegalArgumentException("Cantidad no válida");
        if (quantity > product.getStock())
            throw new OutOfStockException("No hay stock suficiente");
        product.setStock(product.getStock() - quantity);
    }
}
