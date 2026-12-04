package es.us.dp1.teachers.chess.shop.stock;

import es.us.dp1.teachers.chess.shop.Product;

/**
 * Reserva unidades de un producto, descontándolas de su stock.
 *
 *  - Si quantity <= 0 se lanza IllegalArgumentException y el stock no cambia.
 *  - Si quantity es mayor que el stock disponible se lanza OutOfStockException y el stock
 *    NO cambia.
 *  - En otro caso, el stock del producto se reduce exactamente en quantity unidades
 *    (se puede reservar todo el stock disponible, quedando a 0).
 */
public interface StockManager {

    void reserve(Product product, int quantity) throws OutOfStockException;
}
