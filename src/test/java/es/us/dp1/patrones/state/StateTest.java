package es.us.dp1.patrones.state;

import static es.us.dp1.patrones.Fixtures.assertAnnotated;
import static es.us.dp1.patrones.Fixtures.put;
import static org.junit.jupiter.api.Assertions.*;

import org.jpatterns.gof.StatePattern;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.us.dp1.patrones.ajedrez.ChessBoard;
import es.us.dp1.patrones.ajedrez.ChessMatch;
import es.us.dp1.patrones.ajedrez.IllegalMoveException;
import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.PieceType;
import es.us.dp1.patrones.ajedrez.User;

class StateTest {

    private final User white = new User("ana");
    private final User black = new User("luis");
    private ChessMatch match;
    private Piece whitePawn;
    private Piece blackPawn;

    @BeforeEach
    void setUp() {
        match = new ChessMatch();
        match.setCreator(white);
        match.setOpponent(black);
        match.setBoard(new ChessBoard());
        whitePawn = put(match.getBoard(), PieceColor.WHITE, PieceType.PAWN, 5, 2);
        blackPawn = put(match.getBoard(), PieceColor.BLACK, PieceType.PAWN, 5, 7);
        match.changeState(new WhiteMoveState());
    }

    @Test
    void annotations() {
        assertAnnotated(ChessMatchState.class, StatePattern.State.class);
        assertAnnotated(WhiteMoveState.class, StatePattern.ConcreteState.class);
        assertAnnotated(BlackMoveState.class, StatePattern.ConcreteState.class);
        assertAnnotated(ChessMatch.class, StatePattern.Context.class);
    }

    @Test
    void changeStateLinksTheStateWithTheMatch() {
        assertInstanceOf(WhiteMoveState.class, match.getState());
        assertSame(match, match.getState().getMatch());
    }

    @Test
    void whiteMovesAndTheTurnPassesToBlack() {
        match.movePiece(white, 5, 2, 5, 4);
        assertEquals(4, whitePawn.getYPosition());
        assertInstanceOf(BlackMoveState.class, match.getState());
        assertSame(match, match.getState().getMatch());

        match.movePiece(black, 5, 7, 5, 5);
        assertEquals(5, blackPawn.getYPosition());
        assertInstanceOf(WhiteMoveState.class, match.getState());
    }

    @Test
    void blackCannotMoveInWhitesTurn() {
        assertThrows(IllegalMoveException.class, () -> match.movePiece(black, 5, 7, 5, 5));
        assertEquals(7, blackPawn.getYPosition());
        assertInstanceOf(WhiteMoveState.class, match.getState());
    }

    @Test
    void cannotMoveTheRivalsPieces() {
        assertThrows(IllegalMoveException.class, () -> match.movePiece(white, 5, 7, 5, 5));
        assertThrows(IllegalMoveException.class, () -> match.movePiece(white, 1, 1, 1, 2)); // casilla vacía
        assertInstanceOf(WhiteMoveState.class, match.getState());
    }
}
