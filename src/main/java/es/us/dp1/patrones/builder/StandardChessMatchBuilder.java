package es.us.dp1.patrones.builder;

import java.time.LocalDateTime;

import org.jpatterns.gof.BuilderPattern;

import es.us.dp1.patrones.ajedrez.ChessBoard;
import es.us.dp1.patrones.ajedrez.ChessMatch;
import es.us.dp1.patrones.ajedrez.ChessMatchType;
import es.us.dp1.patrones.ajedrez.IllegalMoveException;
import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.PieceType;
import es.us.dp1.patrones.state.WhiteMoveState;

@BuilderPattern.ConcreteBuilder(participants = { ChessMatch.class })
public class StandardChessMatchBuilder extends AbstractChessMatchBuilder {

    private static final PieceType[] BACK_ROW = { PieceType.ROOK, PieceType.KNIGHT, PieceType.BISHOP,
            PieceType.QUEEN, PieceType.KING, PieceType.BISHOP, PieceType.KNIGHT, PieceType.ROOK };

    @Override
    public ChessMatch build() {
        if (creator == null || opponent == null)
            throw new IllegalMoveException("A match needs two players");
        ChessMatch match = new ChessMatch();
        match.setName(name);
        match.setCreator(creator);
        match.setOpponent(opponent);
        match.setType(ChessMatchType.STANDARD);
        match.setStart(start != null ? start : LocalDateTime.now());
        match.setTurnDuration(600L);
        match.setBoard(initialBoard());
        match.changeState(new WhiteMoveState()); // empiezan blancas
        return match;
    }

    private ChessBoard initialBoard() {
        ChessBoard board = new ChessBoard();
        for (int x = 1; x <= 8; x++) {
            board.addPiece(new Piece(PieceColor.WHITE, BACK_ROW[x - 1], x, 1));
            board.addPiece(new Piece(PieceColor.WHITE, PieceType.PAWN, x, 2));
            board.addPiece(new Piece(PieceColor.BLACK, PieceType.PAWN, x, 7));
            board.addPiece(new Piece(PieceColor.BLACK, BACK_ROW[x - 1], x, 8));
        }
        return board;
    }
}
