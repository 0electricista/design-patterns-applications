package es.us.dp1.patrones;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.lang.annotation.Annotation;

import es.us.dp1.patrones.ajedrez.ChessBoard;
import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.PieceType;

/** Utilidades comunes a los tests. */
public final class Fixtures {

    private Fixtures() {
    }

    public static ChessBoard emptyBoard() {
        return new ChessBoard();
    }

    public static Piece put(ChessBoard board, PieceColor color, PieceType type, int x, int y) {
        return board.addPiece(new Piece(color, type, x, y));
    }

    /** Comprueba que una clase lleva una anotación de jpatterns (igual que en el Control Check). */
    public static void assertAnnotated(Class<?> type, Class<? extends Annotation> annotation) {
        assertNotNull(type.getAnnotation(annotation), "La clase/interfaz " + type.getSimpleName()
                + " debería estar anotada con @" + annotation.getEnclosingClass().getSimpleName() + "."
                + annotation.getSimpleName());
    }
}
