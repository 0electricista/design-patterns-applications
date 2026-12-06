package es.us.dp1.patrones.state;

import org.jpatterns.gof.StatePattern;

import es.us.dp1.patrones.ajedrez.ChessMatch;
import es.us.dp1.patrones.ajedrez.IllegalMoveException;
import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.User;

@StatePattern.State
public abstract class ChessMatchState {

    protected ChessMatch match;

    /**
     * Método plantilla: la lógica es común y lo que cambia según el estado
     * (qué jugador, qué color, cuál es el siguiente estado) lo dan las subclases.
     */
    public void movePiece(User user, int fromX, int fromY, int toX, int toY) {
        if (!expectedMovingPlayer().equals(user))
            throw new IllegalMoveException("It is not your turn!");
        Piece piece = match.getBoard().getPieceAt(fromX, fromY);
        if (piece == null || piece.getColor() != expectedTargetColor())
            throw new IllegalMoveException("You cannot move other player's pieces");
        piece.setXPosition(toX);
        piece.setYPosition(toY);
        match.changeState(nextState());
    }

    public abstract PieceColor expectedTargetColor();
    public abstract User expectedMovingPlayer();
    public abstract ChessMatchState nextState();

    public ChessMatch getMatch() { return match; }
    public void setMatch(ChessMatch match) { this.match = match; }
}
