package es.us.dp1.patrones.builder;

import es.us.dp1.patrones.ajedrez.ChessMatch;
import es.us.dp1.patrones.ajedrez.PieceType;

// TODO anotación jpatterns (con participants = { ChessMatch.class })
public class StandardChessMatchBuilder extends AbstractChessMatchBuilder {

    /** Orden de la primera fila, de la columna 1 a la 8. */
    private static final PieceType[] BACK_ROW = { PieceType.ROOK, PieceType.KNIGHT, PieceType.BISHOP,
            PieceType.QUEEN, PieceType.KING, PieceType.BISHOP, PieceType.KNIGHT, PieceType.ROOK };

    /**
     * TODO BUILDER: construye una partida STANDARD:
     *  - si falta creator u opponent -> IllegalMoveException
     *  - nombre y jugadores los que se hayan indicado
     *  - type = STANDARD, turnDuration = 600 segundos
     *  - start = el indicado o, si no hay, LocalDateTime.now()
     *  - tablero con las 32 piezas en la posición inicial:
     *      fila 1 = BACK_ROW blanco, fila 2 = peones blancos,
     *      fila 7 = peones negros,  fila 8 = BACK_ROW negro
     *    (usa board.addPiece(new Piece(color, tipo, x, y)) para que cada pieza apunte a su tablero)
     *  - (opcional, cuando hayas hecho State) estado inicial: new WhiteMoveState()
     */
    @Override
    public ChessMatch build() {
        throw new UnsupportedOperationException("TODO Builder: StandardChessMatchBuilder.build()");
    }
}
