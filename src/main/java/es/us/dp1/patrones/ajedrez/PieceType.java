package es.us.dp1.patrones.ajedrez;

public enum PieceType {
    PAWN("Pawn"), ROOK("Rook"), KNIGHT("Knight"), BISHOP("Bishop"), QUEEN("Queen"), KING("King");

    private final String name;

    PieceType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
