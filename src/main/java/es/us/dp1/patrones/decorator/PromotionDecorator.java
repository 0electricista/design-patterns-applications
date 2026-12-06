package es.us.dp1.patrones.decorator;

import org.jpatterns.gof.DecoratorPattern;

import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.ajedrez.PieceType;
import es.us.dp1.patrones.command.Command;

@DecoratorPattern.ConcreteDecorator
public class PromotionDecorator extends CommandDecorator {

    private final Piece promotedPiece;
    private final PieceType originalType;
    private final PieceType promotedType;

    public PromotionDecorator(Command wrapped, Piece promotedPiece, PieceType promotedType) {
        super(wrapped);
        this.promotedPiece = promotedPiece;
        this.originalType = promotedPiece.getType();
        this.promotedType = promotedType;
    }

    @Override
    public void execute() {
        super.execute();
        promotedPiece.setType(promotedType);
    }

    @Override
    public void undo() {
        promotedPiece.setType(originalType);
        super.undo();
    }

    @Override
    public String toString() {
        return super.toString() + " promoting to " + promotedType.getName();
    }
}
