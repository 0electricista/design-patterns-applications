package es.us.dp1.patrones.prototype;

import static es.us.dp1.patrones.Fixtures.assertAnnotated;
import static es.us.dp1.patrones.Fixtures.put;
import static org.junit.jupiter.api.Assertions.*;

import org.jpatterns.gof.PrototypePattern;
import org.junit.jupiter.api.Test;

import es.us.dp1.patrones.ajedrez.ChessBoard;
import es.us.dp1.patrones.ajedrez.ChessMatch;
import es.us.dp1.patrones.ajedrez.ChessMatchType;
import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.PieceType;
import es.us.dp1.patrones.ajedrez.User;

class PrototypeTest {

    @Test
    void annotations() {
        assertAnnotated(Piece.class, PrototypePattern.ConcretePrototype.class);
        assertAnnotated(ChessBoard.class, PrototypePattern.ConcretePrototype.class);
        assertAnnotated(ChessMatch.class, PrototypePattern.ConcretePrototype.class);
    }

    @Test
    void pieceCloneCopiesValuesButIsAnotherObject() {
        ChessBoard board = new ChessBoard();
        Piece knight = put(board, PieceColor.BLACK, PieceType.KNIGHT, 2, 8);
        Piece copy = knight.clone();
        assertNotSame(knight, copy);
        assertEquals(PieceColor.BLACK, copy.getColor());
        assertEquals(PieceType.KNIGHT, copy.getType());
        assertEquals(2, copy.getXPosition());
        assertEquals(8, copy.getYPosition());
        assertNull(copy.getBoard(), "La copia de una pieza aún no pertenece a ningún tablero");
    }

    @Test
    void boardCloneIsDeep() {
        ChessBoard board = new ChessBoard();
        Piece rook = put(board, PieceColor.WHITE, PieceType.ROOK, 1, 1);
        put(board, PieceColor.BLACK, PieceType.KING, 5, 8);

        ChessBoard copy = board.clone();
        assertNotSame(board, copy);
        assertNotSame(board.getPieces(), copy.getPieces(), "La lista de piezas debe ser otra");
        assertEquals(2, copy.getPieces().size());
        Piece copiedRook = copy.getPieceAt(1, 1);
        assertNotSame(rook, copiedRook, "Las piezas deben ser otras (copia profunda)");
        assertSame(copy, copiedRook.getBoard(), "Las piezas copiadas apuntan al tablero copiado");

        // Mover en la copia no afecta al original
        copiedRook.setYPosition(5);
        assertSame(rook, board.getPieceAt(1, 1));
        assertNull(board.getPieceAt(1, 5));
        // Y añadir piezas tampoco
        copy.getPieces().clear();
        assertEquals(2, board.getPieces().size());
    }

    @Test
    void matchCloneCopiesDataAndClonesTheBoard() {
        ChessMatch match = new ChessMatch();
        match.setName("Revancha");
        match.setCreator(new User("ana"));
        match.setOpponent(new User("luis"));
        match.setType(ChessMatchType.SPEEDY);
        match.setTurnDuration(120L);
        match.setBoard(new ChessBoard());
        put(match.getBoard(), PieceColor.WHITE, PieceType.KING, 5, 1);

        ChessMatch copy = match.clone();
        assertNotSame(match, copy);
        assertEquals("Revancha", copy.getName());
        assertEquals(new User("ana"), copy.getCreator());
        assertEquals(new User("luis"), copy.getOpponent());
        assertEquals(ChessMatchType.SPEEDY, copy.getType());
        assertEquals(120L, copy.getTurnDuration());
        assertNotSame(match.getBoard(), copy.getBoard());
        assertEquals(1, copy.getBoard().getPieces().size());
    }
}
