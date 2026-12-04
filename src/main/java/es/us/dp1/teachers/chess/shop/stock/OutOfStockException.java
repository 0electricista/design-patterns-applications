package es.us.dp1.teachers.chess.shop.stock;

public class OutOfStockException extends Exception {

    public OutOfStockException(String message) {
        super(message);
    }
}
