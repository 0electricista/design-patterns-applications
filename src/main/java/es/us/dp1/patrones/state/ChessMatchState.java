package es.us.dp1.patrones.state;

import es.us.dp1.patrones.ajedrez.ChessMatch;
import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.User;

// TODO anotación jpatterns
public abstract class ChessMatchState {

    protected ChessMatch match;

    /**
     * TODO STATE (método plantilla, común a todos los estados):
     *  1. si user no es expectedMovingPlayer() -> IllegalMoveException("It is not your turn!")
     *  2. busca la pieza en (fromX, fromY); si no hay o no es de expectedTargetColor() -> IllegalMoveException
     *  3. mueve la pieza a (toX, toY)
     *  4. match.changeState(nextState())
     */
    public void movePiece(User user, int fromX, int fromY, int toX, int toY) {
        throw new UnsupportedOperationException("TODO State: ChessMatchState.movePiece()");
    }

    public abstract PieceColor expectedTargetColor();
    public abstract User expectedMovingPlayer();
    public abstract ChessMatchState nextState();

    public ChessMatch getMatch() { return match; }
    public void setMatch(ChessMatch match) { this.match = match; }
}
