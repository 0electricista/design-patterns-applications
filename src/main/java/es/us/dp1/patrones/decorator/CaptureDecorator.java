package es.us.dp1.patrones.decorator;

import org.jpatterns.gof.DecoratorPattern;

import es.us.dp1.patrones.ajedrez.ChessBoard;
import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.command.Command;

@DecoratorPattern.ConcreteDecorator
public class CaptureDecorator extends CommandDecorator {

    private final Piece capturedPiece;
    private final ChessBoard board;
    private final String capturedName;

    public CaptureDecorator(Command wrapped, Piece capturedPiece) {
        super(wrapped);
        this.capturedPiece = capturedPiece;
        this.board = capturedPiece.getBoard();
        this.capturedName = capturedPiece.getColor() + " " + capturedPiece.getType().getName();
    }

    @Override
    public void execute() {
        // La pieza capturada sale del tablero ANTES de que el atacante ocupe su casilla
        board.getPieces().remove(capturedPiece);
        capturedPiece.setBoard(null);
        super.execute();
    }

    @Override
    public void undo() {
        // Exactamente el orden inverso a execute
        super.undo();
        board.addPiece(capturedPiece);
    }

    @Override
    public String toString() {
        return super.toString() + " capturing " + capturedName;
    }
}
