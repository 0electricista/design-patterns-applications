package es.us.dp1.patrones.ajedrez;

import java.util.ArrayList;
import java.util.List;

import org.jpatterns.gof.PrototypePattern;

@PrototypePattern.ConcretePrototype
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
     * PROTOTYPE: copia PROFUNDA. Lista nueva, piezas nuevas (clonadas) y cada
     * pieza nueva apunta al tablero nuevo.
     */
    @Override
    public ChessBoard clone() {
        ChessBoard copy = new ChessBoard();
        copy.pieces = new ArrayList<>(pieces.size());
        for (Piece piece : pieces)
            copy.addPiece(piece.clone());
        return copy;
    }

    public List<Piece> getPieces() { return pieces; }
    public void setPieces(List<Piece> pieces) { this.pieces = pieces; }
}
