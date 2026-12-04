package es.us.dp1.teachers.chess.shop.stock;

import es.us.dp1.teachers.chess.shop.Product;

public class AlwaysOutOfStockManager implements StockManager {

    @Override
    public void reserve(Product product, int quantity) throws OutOfStockException {
        throw new OutOfStockException("No hay stock suficiente");
    }
}
