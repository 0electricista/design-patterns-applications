package es.us.dp1.patrones.composite;

import static es.us.dp1.patrones.Fixtures.assertAnnotated;
import static es.us.dp1.patrones.Fixtures.put;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.jpatterns.gof.CompositePattern;
import org.junit.jupiter.api.Test;

import es.us.dp1.patrones.ajedrez.ChessBoard;
import es.us.dp1.patrones.ajedrez.IllegalMoveException;
import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.PieceType;
import es.us.dp1.patrones.command.Command;
import es.us.dp1.patrones.command.MovePieceCommand;

class CompositeTest {

    @Test
    void annotations() {
        assertAnnotated(Command.class, CompositePattern.Component.class);
        assertAnnotated(MovePieceCommand.class, CompositePattern.Leaf.class);
        assertAnnotated(CompositeCommand.class, CompositePattern.Composite.class);
    }

    @Test
    void castlingMovesKingAndRookAsOneCommand() {
        ChessBoard board = new ChessBoard();
        Piece king = put(board, PieceColor.WHITE, PieceType.KING, 5, 1);
        Piece rook = put(board, PieceColor.WHITE, PieceType.ROOK, 8, 1);

        Command castling = Castling.kingSide(board, PieceColor.WHITE);
        assertInstanceOf(CompositeCommand.class, castling);
        castling.execute();
        assertSame(king, board.getPieceAt(7, 1));
        assertSame(rook, board.getPieceAt(6, 1));

        castling.undo();
        assertSame(king, board.getPieceAt(5, 1));
        assertSame(rook, board.getPieceAt(8, 1));
        assertEquals("Castling: WHITE King from (5, 1) to (7, 1) + WHITE Rook from (8, 1) to (6, 1)",
                castling.getDescription());
    }

    @Test
    void castlingNotAllowedIfTheWayIsBlocked() {
        ChessBoard board = new ChessBoard();
        put(board, PieceColor.BLACK, PieceType.KING, 5, 8);
        put(board, PieceColor.BLACK, PieceType.ROOK, 8, 8);
        put(board, PieceColor.BLACK, PieceType.KNIGHT, 7, 8);
        assertThrows(IllegalMoveException.class, () -> Castling.kingSide(board, PieceColor.BLACK));
    }

    /** Comando de prueba que apunta en una lista lo que se ejecuta/deshace. */
    private record Log(List<String> log, String name) implements Command {
        public void execute() { log.add("+" + name); }
        public void undo() { log.add("-" + name); }
        public String toString() { return name; }
    }

    @Test
    void compositesCanContainCompositesAndUndoInReverseOrder() {
        List<String> log = new ArrayList<>();
        CompositeCommand inner = new CompositeCommand("inner", new Log(log, "b"), new Log(log, "c"));
        CompositeCommand outer = new CompositeCommand("outer", new Log(log, "a")).add(inner).add(new Log(log, "d"));

        assertEquals(3, outer.getChildren().size());
        outer.execute();
        assertEquals(List.of("+a", "+b", "+c", "+d"), log);
        log.clear();
        outer.undo();
        assertEquals(List.of("-d", "-c", "-b", "-a"), log);
        assertEquals("outer: a + inner: b + c + d", outer.toString());
    }
}
