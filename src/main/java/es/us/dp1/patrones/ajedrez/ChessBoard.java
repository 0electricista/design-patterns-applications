package es.us.dp1.patrones.ajedrez;

import java.util.ArrayList;
import java.util.List;

// TODO anotación jpatterns (ejercicio Prototype)
public class ChessBoard implements Cloneable {

    private List<Piece> pieces = new ArrayList<>();

    public Piece getPieceAt(int x, int y) {
        return pieces.stream()
                .filter(p -> p.getXPosition() == x && p.getYPosition() == y)
                .findFirst().orElse(null);
    }

    /** Añade la pieza al tablero y le asigna este tablero. */
    public Piece addPiece(Piece piece) {
        piece.setBoard(this);
        pieces.add(piece);
        return piece;
    }

    /**
     * TODO PROTOTYPE: copia PROFUNDA del tablero.
     *  - una lista de piezas NUEVA,
     *  - con una copia (clone) de cada pieza,
     *  - y cada pieza copiada debe apuntar al tablero NUEVO (pista: addPiece).
     */
    @Override
    public ChessBoard clone() {
        throw new UnsupportedOperationException("TODO Prototype: ChessBoard.clone()");
    }

    public List<Piece> getPieces() { return pieces; }
    public void setPieces(List<Piece> pieces) { this.pieces = pieces; }
}
