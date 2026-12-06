package es.us.dp1.patrones.decorator;

import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.command.Command;

// TODO anotación jpatterns
public class CaptureDecorator extends CommandDecorator {

    /** TODO: guarda la pieza capturada, su tablero y su nombre ("BLACK Pawn"). */
    public CaptureDecorator(Command wrapped, Piece capturedPiece) {
        super(wrapped);
    }

    /** TODO: quita la pieza capturada del tablero (y pon su board a null) y DESPUÉS ejecuta el envuelto. */
    @Override
    public void execute() {
        throw new UnsupportedOperationException("TODO Decorator: captura");
    }

    /** TODO: exactamente al revés que execute. */
    @Override
    public void undo() {
        throw new UnsupportedOperationException("TODO Decorator: captura");
    }

    /** TODO: descripción del envuelto + " capturing BLACK Pawn" */
    @Override
    public String toString() {
        return super.toString();
    }
}
