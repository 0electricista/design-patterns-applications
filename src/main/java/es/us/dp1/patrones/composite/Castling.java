package es.us.dp1.patrones.composite;

import es.us.dp1.patrones.ajedrez.ChessBoard;
import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.command.Command;

/** El enroque corto son DOS movimientos que se hacen (y deshacen) como uno solo. */
public final class Castling {

    private Castling() {
    }

    /**
     * TODO COMPOSITE: enroque corto en la fila 1 (blancas) u 8 (negras).
     *  - Rey en columna 5 y torre en columna 8; columnas 6 y 7 vacías. Si no -> IllegalMoveException.
     *  - Devuelve un CompositeCommand con etiqueta "Castling" con: rey 5 -> 7 y torre 8 -> 6.
     */
    public static Command kingSide(ChessBoard board, PieceColor color) {
        throw new UnsupportedOperationException("TODO Composite: Castling.kingSide");
    }
}
