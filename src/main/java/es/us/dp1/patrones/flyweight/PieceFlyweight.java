package es.us.dp1.patrones.flyweight;

import java.util.List;

import es.us.dp1.patrones.ajedrez.ChessBoard;
import es.us.dp1.patrones.ajedrez.Piece;
import es.us.dp1.patrones.ajedrez.PieceColor;
import es.us.dp1.patrones.ajedrez.PieceType;

/**
 * Estado INTRÍNSECO (compartido e inmutable): tipo, color y reglas de movimiento.
 * El estado EXTRÍNSECO (tablero y coordenadas) llega como parámetro.
 *
 * Las reglas de movimiento ya están hechas (son ajedrez, no el patrón).
 * Fíjate en lo que hace de esto un flyweight: final, campos final, constructor de paquete.
 */
// TODO anotación jpatterns
public final class PieceFlyweight {

    private static final List<int[]> STRAIGHT = List.of(new int[] { 1, 0 }, new int[] { -1, 0 },
            new int[] { 0, 1 }, new int[] { 0, -1 });
    private static final List<int[]> DIAGONAL = List.of(new int[] { 1, 1 }, new int[] { 1, -1 },
            new int[] { -1, 1 }, new int[] { -1, -1 });
    private static final List<int[]> ALL = List.of(new int[] { 1, 0 }, new int[] { -1, 0 }, new int[] { 0, 1 },
            new int[] { 0, -1 }, new int[] { 1, 1 }, new int[] { 1, -1 }, new int[] { -1, 1 }, new int[] { -1, -1 });
    private static final List<int[]> KNIGHT = List.of(new int[] { 1, 2 }, new int[] { 2, 1 }, new int[] { -1, 2 },
            new int[] { -2, 1 }, new int[] { 1, -2 }, new int[] { 2, -1 }, new int[] { -1, -2 }, new int[] { -2, -1 });

    private final PieceType type;
    private final PieceColor color;
    private final List<int[]> directions;
    private final boolean sliding;

    // Constructor de paquete: solo la factoría crea flyweights
    PieceFlyweight(PieceType type, PieceColor color) {
        this.type = type;
        this.color = color;
        this.sliding = type == PieceType.QUEEN || type == PieceType.ROOK || type == PieceType.BISHOP;
        this.directions = switch (type) {
            case ROOK -> STRAIGHT;
            case BISHOP -> DIAGONAL;
            case QUEEN, KING -> ALL;
            case KNIGHT -> KNIGHT;
            case PAWN -> List.of();
        };
    }

    public PieceType getType() { return type; }
    public PieceColor getColor() { return color; }

    /** ¿Puede una pieza de este tipo/color ir de (fromX, fromY) a (toX, toY) en este tablero? */
    public boolean isValidMove(ChessBoard board, int fromX, int fromY, int toX, int toY) {
        if (toX < 1 || toX > 8 || toY < 1 || toY > 8)
            return false;
        Piece destination = board.getPieceAt(toX, toY);
        if (destination != null && destination.getColor() == color)
            return false;
        if (type == PieceType.PAWN)
            return isValidPawnMove(board, fromX, fromY, toX, toY);
        return directions.stream().anyMatch(d -> reaches(board, d, fromX, fromY, toX, toY));
    }

    private boolean reaches(ChessBoard board, int[] d, int fromX, int fromY, int toX, int toY) {
        int x = fromX + d[0];
        int y = fromY + d[1];
        while (x >= 1 && x <= 8 && y >= 1 && y <= 8) {
            if (x == toX && y == toY)
                return true;
            if (!sliding || board.getPieceAt(x, y) != null)
                return false;
            x += d[0];
            y += d[1];
        }
        return false;
    }

    private boolean isValidPawnMove(ChessBoard board, int fromX, int fromY, int toX, int toY) {
        int forward = color == PieceColor.WHITE ? 1 : -1;
        int startRow = color == PieceColor.WHITE ? 2 : 7;
        Piece destination = board.getPieceAt(toX, toY);
        if (toX == fromX && toY == fromY + forward)
            return destination == null;
        if (toX == fromX && fromY == startRow && toY == fromY + 2 * forward)
            return destination == null && board.getPieceAt(fromX, fromY + forward) == null;
        return Math.abs(toX - fromX) == 1 && toY == fromY + forward && destination != null;
    }
}
