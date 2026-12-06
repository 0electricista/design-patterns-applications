package es.us.dp1.patrones.state;

import org.jpatterns.gof.StatePattern;

import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.User;

@StatePattern.ConcreteState
public class WhiteMoveState extends ChessMatchState {

    @Override
    public PieceColor expectedTargetColor() {
        return PieceColor.WHITE;
    }

    @Override
    public User expectedMovingPlayer() {
        return match.getCreator();
    }

    @Override
    public ChessMatchState nextState() {
        return new BlackMoveState();
    }
}
