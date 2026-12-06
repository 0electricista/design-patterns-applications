package es.us.dp1.patrones.decorator;

import static es.us.dp1.patrones.Fixtures.assertAnnotated;
import static es.us.dp1.patrones.Fixtures.put;
import static org.junit.jupiter.api.Assertions.*;

import org.jpatterns.gof.DecoratorPattern;
import org.junit.jupiter.api.Test;

import es.us.dp1.patrones.ajedrez.ChessBoard;
import es.us.dp1.patrones.ajedrez.IllegalMoveException;
import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.PieceType;
import es.us.dp1.patrones.command.Command;
import es.us.dp1.patrones.command.MovePieceCommand;

class DecoratorTest {

    @Test
    void annotations() {
        assertAnnotated(CommandDecorator.class, DecoratorPattern.Decorator.class);
        assertAnnotated(CaptureDecorator.class, DecoratorPattern.ConcreteDecorator.class);
        assertAnnotated(PromotionDecorator.class, DecoratorPattern.ConcreteDecorator.class);
    }

    @Test
    void captureRemovesThePieceAndUndoRestoresIt() {
        ChessBoard board = new ChessBoard();
        Piece rook = put(board, PieceColor.WHITE, PieceType.ROOK, 1, 1);
        Piece pawn = put(board, PieceColor.BLACK, PieceType.PAWN, 1, 7);

        Command command = new CaptureDecorator(new MovePieceCommand(rook, 1, 7), pawn);
        command.execute();
        assertSame(rook, board.getPieceAt(1, 7));
        assertEquals(1, board.getPieces().size());
        assertNull(pawn.getBoard());

        command.undo();
        assertSame(rook, board.getPieceAt(1, 1));
        assertSame(pawn, board.getPieceAt(1, 7));
        assertSame(board, pawn.getBoard());
        assertEquals("WHITE Rook from (1, 1) to (1, 7) capturing BLACK Pawn", command.getDescription());
    }

    @Test
    void promotionChangesTheTypeAndUndoRestoresIt() {
        ChessBoard board = new ChessBoard();
        Piece pawn = put(board, PieceColor.WHITE, PieceType.PAWN, 3, 7);
        Command command = new PromotionDecorator(new MovePieceCommand(pawn, 3, 8), pawn, PieceType.QUEEN);

        command.execute();
        assertEquals(PieceType.QUEEN, pawn.getType());
        assertEquals(8, pawn.getYPosition());
        command.undo();
        assertEquals(PieceType.PAWN, pawn.getType());
        assertEquals(7, pawn.getYPosition());
        assertTrue(command.getDescription().endsWith("promoting to Queen"));
    }

    @Test
    void decoratorsCanBeStackedWithoutNewClasses() {
        ChessBoard board = new ChessBoard();
        Piece pawn = put(board, PieceColor.WHITE, PieceType.PAWN, 2, 7);
        Piece rook = put(board, PieceColor.BLACK, PieceType.ROOK, 1, 8);

        Command command = MoveCommands.forMove(board, pawn, 1, 8);
        assertInstanceOf(PromotionDecorator.class, command);
        assertInstanceOf(CaptureDecorator.class, ((CommandDecorator) command).getWrapped());
        assertInstanceOf(MovePieceCommand.class,
                ((CommandDecorator) ((CommandDecorator) command).getWrapped()).getWrapped());

        command.execute();
        assertEquals(PieceType.QUEEN, pawn.getType());
        assertSame(pawn, board.getPieceAt(1, 8));
        assertTrue(command.getDescription().contains("capturing BLACK Rook"));
        assertTrue(command.getDescription().contains("promoting to Queen"));

        command.undo();
        assertEquals(PieceType.PAWN, pawn.getType());
        assertSame(pawn, board.getPieceAt(2, 7));
        assertSame(rook, board.getPieceAt(1, 8));
    }

    @Test
    void simpleMovesAreNotDecorated() {
        ChessBoard board = new ChessBoard();
        Piece pawn = put(board, PieceColor.WHITE, PieceType.PAWN, 2, 2);
        put(board, PieceColor.WHITE, PieceType.ROOK, 2, 4);
        assertInstanceOf(MovePieceCommand.class, MoveCommands.forMove(board, pawn, 2, 3));
        assertThrows(IllegalMoveException.class, () -> MoveCommands.forMove(board, pawn, 2, 4));
    }
}
