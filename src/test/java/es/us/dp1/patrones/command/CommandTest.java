package es.us.dp1.patrones.command;

import static es.us.dp1.patrones.Fixtures.assertAnnotated;
import static es.us.dp1.patrones.Fixtures.put;
import static org.junit.jupiter.api.Assertions.*;

import org.jpatterns.gof.CommandPattern;
import org.junit.jupiter.api.Test;

import es.us.dp1.patrones.ajedrez.ChessBoard;
import es.us.dp1.patrones.ajedrez.ChessMatch;
import es.us.dp1.patrones.ajedrez.IllegalMoveException;
import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.PieceType;

class CommandTest {

    @Test
    void annotations() {
        assertAnnotated(Command.class, CommandPattern.Command.class);
        assertAnnotated(MovePieceCommand.class, CommandPattern.ConcreteCommand.class);
        assertAnnotated(ChessMatch.class, CommandPattern.Invoker.class);
    }

    @Test
    void moveCommandExecutesAndUndoes() {
        ChessBoard board = new ChessBoard();
        Piece knight = put(board, PieceColor.WHITE, PieceType.KNIGHT, 2, 1);
        Command move = new MovePieceCommand(knight, 3, 3);

        move.execute();
        assertSame(knight, board.getPieceAt(3, 3));
        move.undo();
        assertSame(knight, board.getPieceAt(2, 1));
        assertNull(board.getPieceAt(3, 3));
        assertEquals("WHITE Knight from (2, 1) to (3, 3)", move.getDescription());
    }

    @Test
    void invokerKeepsTheHistoryAndUndoesInReverseOrder() {
        ChessMatch match = new ChessMatch();
        match.setBoard(new ChessBoard());
        Piece pawn = put(match.getBoard(), PieceColor.WHITE, PieceType.PAWN, 4, 2);

        match.executeCommand(new MovePieceCommand(pawn, 4, 4));
        match.executeCommand(new MovePieceCommand(pawn, 4, 5));
        assertEquals(2, match.getCommandsHistory().size());
        assertEquals(5, pawn.getYPosition());

        match.undoLastCommand();
        assertEquals(4, pawn.getYPosition());
        assertEquals(1, match.getCommandsHistory().size());
        match.undoLastCommand();
        assertEquals(2, pawn.getYPosition());
        assertTrue(match.getCommandsHistory().isEmpty());

        assertThrows(IllegalMoveException.class, match::undoLastCommand);
    }
}
