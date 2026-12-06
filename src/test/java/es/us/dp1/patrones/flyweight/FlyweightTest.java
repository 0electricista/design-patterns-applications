package es.us.dp1.patrones.flyweight;

import static es.us.dp1.patrones.Fixtures.assertAnnotated;
import static es.us.dp1.patrones.Fixtures.put;
import static org.junit.jupiter.api.Assertions.*;

import org.jpatterns.gof.FlyweightPattern;
import org.junit.jupiter.api.Test;

import es.us.dp1.patrones.ajedrez.ChessBoard;
import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.PieceType;

class FlyweightTest {

    @Test
    void annotations() {
        assertAnnotated(PieceFlyweight.class, FlyweightPattern.Flyweight.class);
        assertAnnotated(PieceFlyweightFactory.class, FlyweightPattern.FlyweightFactory.class);
    }

    @Test
    void sameTypeAndColorShareTheSameInstance() {
        PieceFlyweightFactory factory = new PieceFlyweightFactory();
        PieceFlyweight a = factory.get(PieceType.KNIGHT, PieceColor.WHITE);
        PieceFlyweight b = factory.get(PieceType.KNIGHT, PieceColor.WHITE);
        PieceFlyweight c = factory.get(PieceType.KNIGHT, PieceColor.BLACK);
        assertSame(a, b);
        assertNotSame(a, c);
        assertEquals(PieceType.KNIGHT, a.getType());
        assertEquals(PieceColor.BLACK, c.getColor());
        assertEquals(2, factory.poolSize());
    }

    @Test
    void aWholeBoardNeedsOnlyTwelveFlyweights() {
        PieceFlyweightFactory factory = new PieceFlyweightFactory();
        var board = new ChessBoard();
        // 32 piezas de la posición inicial (sin depender del Builder)
        PieceType[] row = { PieceType.ROOK, PieceType.KNIGHT, PieceType.BISHOP, PieceType.QUEEN,
                PieceType.KING, PieceType.BISHOP, PieceType.KNIGHT, PieceType.ROOK };
        for (int x = 1; x <= 8; x++) {
            put(board, PieceColor.WHITE, row[x - 1], x, 1);
            put(board, PieceColor.WHITE, PieceType.PAWN, x, 2);
            put(board, PieceColor.BLACK, PieceType.PAWN, x, 7);
            put(board, PieceColor.BLACK, row[x - 1], x, 8);
        }
        for (Piece p : board.getPieces())
            factory.get(p.getType(), p.getColor());
        assertEquals(32, board.getPieces().size());
        assertEquals(12, factory.poolSize());
    }

    @Test
    void movementRulesUseTheExtrinsicState() {
        PieceFlyweightFactory factory = new PieceFlyweightFactory();
        ChessBoard board = new ChessBoard();
        put(board, PieceColor.WHITE, PieceType.ROOK, 1, 1);
        put(board, PieceColor.WHITE, PieceType.PAWN, 1, 4);
        put(board, PieceColor.BLACK, PieceType.PAWN, 2, 5);

        PieceFlyweight rook = factory.get(PieceType.ROOK, PieceColor.WHITE);
        assertTrue(rook.isValidMove(board, 1, 1, 1, 3));
        assertFalse(rook.isValidMove(board, 1, 1, 1, 6), "La torre no salta piezas");
        assertFalse(rook.isValidMove(board, 1, 1, 2, 2), "La torre no va en diagonal");
        assertFalse(rook.isValidMove(board, 1, 1, 1, 4), "No se puede comer una pieza propia");

        PieceFlyweight knight = factory.get(PieceType.KNIGHT, PieceColor.WHITE);
        assertTrue(knight.isValidMove(board, 2, 1, 3, 3));
        assertFalse(knight.isValidMove(board, 2, 1, 2, 3));

        PieceFlyweight pawn = factory.get(PieceType.PAWN, PieceColor.WHITE);
        assertTrue(pawn.isValidMove(board, 1, 4, 2, 5), "El peón come en diagonal");
        assertTrue(pawn.isValidMove(board, 1, 4, 1, 5));
        assertFalse(pawn.isValidMove(board, 1, 4, 1, 6));
    }
}
