package es.us.dp1.patrones.state;

import org.jpatterns.gof.StatePattern;

import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.User;

@StatePattern.ConcreteState
public class BlackMoveState extends ChessMatchState {

    @Override
    public PieceColor expectedTargetColor() {
        return PieceColor.BLACK;
    }

    @Override
    public User expectedMovingPlayer() {
        return match.getOpponent();
    }

    @Override
    public ChessMatchState nextState() {
        return new WhiteMoveState();
    }
}
