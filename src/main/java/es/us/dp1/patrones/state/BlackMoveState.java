package es.us.dp1.patrones.state;

import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.User;

// TODO anotación jpatterns
public class BlackMoveState extends ChessMatchState {

    // TODO STATE: ¿qué color se mueve en este turno?
    @Override
    public PieceColor expectedTargetColor() {
        throw new UnsupportedOperationException("TODO State");
    }

    // TODO STATE: ¿qué jugador mueve? (creator = blancas, opponent = negras)
    @Override
    public User expectedMovingPlayer() {
        throw new UnsupportedOperationException("TODO State");
    }

    // TODO STATE: ¿a qué estado se pasa después de mover?
    @Override
    public ChessMatchState nextState() {
        throw new UnsupportedOperationException("TODO State");
    }
}
