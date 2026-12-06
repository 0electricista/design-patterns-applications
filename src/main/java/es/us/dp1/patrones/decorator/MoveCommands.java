package es.us.dp1.patrones.decorator;

import es.us.dp1.patrones.ajedrez.ChessBoard;
import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.command.Command;

/** Decide qué "capas" (decoradores) lleva un movimiento. */
public final class MoveCommands {

    private MoveCommands() {
    }

    /**
     * TODO DECORATOR:
     *  1. empieza con un MovePieceCommand
     *  2. si en el destino hay una pieza rival -> envuélvelo en CaptureDecorator
     *     (si es propia -> IllegalMoveException)
     *  3. si es un peón que llega a la última fila (8 blancas, 1 negras) -> envuélvelo en PromotionDecorator(QUEEN)
     */
    public static Command forMove(ChessBoard board, Piece piece, int toX, int toY) {
        throw new UnsupportedOperationException("TODO Decorator: MoveCommands.forMove");
    }
}
