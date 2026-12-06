package es.us.dp1.patrones.command;

import org.jpatterns.gof.CommandPattern;
import org.jpatterns.gof.CompositePattern;

import es.us.dp1.patrones.ajedrez.Piece;

@CommandPattern.ConcreteCommand
@CompositePattern.Leaf
public class MovePieceCommand implements Command {

    private final Piece piece; // el Receiver
    private final int fromX;
    private final int fromY;
    private final int toX;
    private final int toY;
    // Se guarda el nombre porque el tipo de la pieza puede cambiar (promoción)
    private final String pieceName;

    public MovePieceCommand(Piece piece, int toX, int toY) {
        this.piece = piece;
        this.fromX = piece.getXPosition();
        this.fromY = piece.getYPosition();
        this.toX = toX;
        this.toY = toY;
        this.pieceName = piece.getColor() + " " + piece.getType().getName();
    }

    @Override
    public void execute() {
        piece.setXPosition(toX);
        piece.setYPosition(toY);
    }

    @Override
    public void undo() {
        piece.setXPosition(fromX);
        piece.setYPosition(fromY);
    }

    public Piece getPiece() { return piece; }

    @Override
    public String toString() {
        return pieceName + " from (" + fromX + ", " + fromY + ") to (" + toX + ", " + toY + ")";
    }
}
