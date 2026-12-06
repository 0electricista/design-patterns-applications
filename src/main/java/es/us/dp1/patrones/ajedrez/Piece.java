package es.us.dp1.patrones.ajedrez;

import org.jpatterns.gof.PrototypePattern;

@PrototypePattern.ConcretePrototype
public class Piece implements Cloneable {

    private int xPosition;
    private int yPosition;
    private PieceType type;
    private PieceColor color;
    private ChessBoard board;

    public Piece() {
    }

    public Piece(PieceColor color, PieceType type, int x, int y) {
        this.color = color;
        this.type = type;
        this.xPosition = x;
        this.yPosition = y;
    }

    /**
     * PROTOTYPE: copia de la pieza. La copia NO pertenece a ningún tablero
     * (el tablero que se clona es quien se la asigna).
     */
    @Override
    public Piece clone() {
        Piece copy = new Piece(color, type, xPosition, yPosition);
        copy.setBoard(null);
        return copy;
    }

    public int getXPosition() { return xPosition; }
    public void setXPosition(int xPosition) { this.xPosition = xPosition; }
    public int getYPosition() { return yPosition; }
    public void setYPosition(int yPosition) { this.yPosition = yPosition; }
    public PieceType getType() { return type; }
    public void setType(PieceType type) { this.type = type; }
    public PieceColor getColor() { return color; }
    public void setColor(PieceColor color) { this.color = color; }
    public ChessBoard getBoard() { return board; }
    public void setBoard(ChessBoard board) { this.board = board; }

    @Override
    public String toString() {
        return color + " " + type.getName() + " (" + xPosition + ", " + yPosition + ")";
    }
}
