package es.us.dp1.patrones.decorator;

import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.ajedrez.PieceType;
import es.us.dp1.patrones.command.Command;

// TODO anotación jpatterns
public class PromotionDecorator extends CommandDecorator {

    /** TODO: guarda la pieza, su tipo ORIGINAL y el tipo al que promociona. */
    public PromotionDecorator(Command wrapped, Piece promotedPiece, PieceType promotedType) {
        super(wrapped);
    }

    /** TODO: ejecuta el envuelto y cambia el tipo de la pieza. */
    @Override
    public void execute() {
        throw new UnsupportedOperationException("TODO Decorator: promoción");
    }

    /** TODO: al revés. */
    @Override
    public void undo() {
        throw new UnsupportedOperationException("TODO Decorator: promoción");
    }

    /** TODO: descripción del envuelto + " promoting to Queen" */
    @Override
    public String toString() {
        return super.toString();
    }
}
