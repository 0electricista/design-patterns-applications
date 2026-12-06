package es.us.dp1.patrones.composite;

import es.us.dp1.patrones.ajedrez.ChessBoard;
import es.us.dp1.patrones.ajedrez.IllegalMoveException;
import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.PieceType;
import es.us.dp1.patrones.command.Command;
import es.us.dp1.patrones.command.MovePieceCommand;

/** El enroque corto son DOS movimientos que se hacen (y deshacen) como uno solo. */
public final class Castling {

    private Castling() {
    }

    public static Command kingSide(ChessBoard board, PieceColor color) {
        int row = color == PieceColor.WHITE ? 1 : 8;
        Piece king = board.getPieceAt(5, row);
        Piece rook = board.getPieceAt(8, row);
        if (king == null || king.getType() != PieceType.KING || rook == null || rook.getType() != PieceType.ROOK
                || board.getPieceAt(6, row) != null || board.getPieceAt(7, row) != null)
            throw new IllegalMoveException("Castling not allowed");
        return new CompositeCommand("Castling",
                new MovePieceCommand(king, 7, row),
                new MovePieceCommand(rook, 6, row));
    }
}
