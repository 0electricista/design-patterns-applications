package es.us.dp1.patrones.decorator;

import es.us.dp1.patrones.ajedrez.ChessBoard;
import es.us.dp1.patrones.ajedrez.IllegalMoveException;
import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.PieceType;
import es.us.dp1.patrones.command.Command;
import es.us.dp1.patrones.command.MovePieceCommand;

/** Decide qué "capas" (decoradores) lleva un movimiento. */
public final class MoveCommands {

    private MoveCommands() {
    }

    public static Command forMove(ChessBoard board, Piece piece, int toX, int toY) {
        Command command = new MovePieceCommand(piece, toX, toY);
        Piece target = board.getPieceAt(toX, toY);
        if (target != null) {
            if (target.getColor() == piece.getColor())
                throw new IllegalMoveException("You cannot capture your own piece");
            command = new CaptureDecorator(command, target);
        }
        int lastRow = piece.getColor() == PieceColor.WHITE ? 8 : 1;
        if (piece.getType() == PieceType.PAWN && toY == lastRow)
            command = new PromotionDecorator(command, piece, PieceType.QUEEN);
        return command;
    }
}
